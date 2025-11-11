package finance.service.analytics;

import finance.domain.FinanceOperationType;
import finance.domain.Operation;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class GroupByCategoryStrategy implements AnalyticsStrategy {

    @Override
    public String getName() {
        return "Группировка по категориям";
    }

    @Override
    public Object analyze(List<Operation> operations) {
        Map<Long, Double> incomeByCategory = operations.stream()
                .filter(op -> op.getType() == FinanceOperationType.INCOME)
                .collect(Collectors.groupingBy(
                        Operation::getCategoryId,
                        Collectors.summingDouble(Operation::getAmount)
                ));

        Map<Long, Double> expenseByCategory = operations.stream()
                .filter(op -> op.getType() == FinanceOperationType.EXPENSE)
                .collect(Collectors.groupingBy(
                        Operation::getCategoryId,
                        Collectors.summingDouble(Operation::getAmount)
                ));

        return new GroupByCategoryResult(incomeByCategory, expenseByCategory);
    }

    public static class GroupByCategoryResult {
        public final Map<Long, Double> incomeByCategory;
        public final Map<Long, Double> expenseByCategory;

        public GroupByCategoryResult(Map<Long, Double> incomeByCategory, Map<Long, Double> expenseByCategory) {
            this.incomeByCategory = incomeByCategory;
            this.expenseByCategory = expenseByCategory;
        }
    }
}
