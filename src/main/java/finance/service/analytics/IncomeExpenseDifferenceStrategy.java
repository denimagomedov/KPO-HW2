package finance.service.analytics;

import finance.domain.FinanceOperationType;
import finance.domain.Operation;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class IncomeExpenseDifferenceStrategy implements AnalyticsStrategy {

    @Override
    public String getName() {
        return "Разница доходов и расходов";
    }

    @Override
    public Object analyze(List<Operation> operations) {
        double totalIncome = operations.stream()
                .filter(op -> op.getType() == FinanceOperationType.INCOME)
                .mapToDouble(Operation::getAmount)
                .sum();

        double totalExpense = operations.stream()
                .filter(op -> op.getType() == FinanceOperationType.EXPENSE)
                .mapToDouble(Operation::getAmount)
                .sum();

        return new IncomeExpenseResult(totalIncome, totalExpense, totalIncome - totalExpense);
    }

    public static class IncomeExpenseResult {
        public final double totalIncome;
        public final double totalExpense;
        public final double difference;

        public IncomeExpenseResult(double totalIncome, double totalExpense, double difference) {
            this.totalIncome = totalIncome;
            this.totalExpense = totalExpense;
            this.difference = difference;
        }
    }
}
