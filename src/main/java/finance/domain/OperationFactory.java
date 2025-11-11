package finance.domain;

import org.springframework.stereotype.Component;

@Component
public class OperationFactory {
    public Operation createOperation(FinanceOperationType type, Long bankAccountId,
                                     double amount, Long categoryId, String description) {
        if (bankAccountId == null) {
            throw new IllegalArgumentException("ID Bank Account не может быть нулевым");
        }
        if (categoryId == null) {
            throw new IllegalArgumentException("ID Category не может быть нулевым");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма операции должна быть положительной");
        }

        return new Operation(type, bankAccountId, amount, categoryId, description);
    }
}
