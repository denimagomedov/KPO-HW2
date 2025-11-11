package finance.command;

import finance.domain.FinanceOperationType;
import finance.domain.Operation;
import finance.service.FinancialFacade;

public class AddOperationCommand implements Command {
    private final FinancialFacade financialFacade;
    private final FinanceOperationType type;
    private final Long accountId;
    private final double amount;
    private final Long categoryId;
    private final String description;
    private Operation result;

    public AddOperationCommand(FinancialFacade financialFacade, FinanceOperationType type,
                               Long accountId, double amount, Long categoryId, String description) {
        this.financialFacade = financialFacade;
        this.type = type;
        this.accountId = accountId;
        this.amount = amount;
        this.categoryId = categoryId;
        this.description = description;
    }

    @Override
    public void execute() {
        if (type == FinanceOperationType.INCOME) {
            result = financialFacade.createIncomeOperation(accountId, amount, categoryId, description);
        } else {
            result = financialFacade.createExpenseOperation(accountId, amount, categoryId, description);
        }
    }

    @Override
    public String getName() {
        return "Add " + type + " Operation";
    }

    public Operation getResult() {
        return result;
    }
}
