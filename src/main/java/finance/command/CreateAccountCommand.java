package finance.command;

import finance.domain.BankAccount;
import finance.service.FinancialFacade;

public class CreateAccountCommand implements Command {
    private final FinancialFacade financialFacade;
    private final String accountName;
    private final double initialBalance;
    private BankAccount result;

    public CreateAccountCommand(FinancialFacade financialFacade, String accountName, double initialBalance) {
        this.financialFacade = financialFacade;
        this.accountName = accountName;
        this.initialBalance = initialBalance;
    }

    @Override
    public void execute() {
        result = financialFacade.createAccount(accountName, initialBalance);
    }

    @Override
    public String getName() {
        return "Создан счёт - " + accountName;
    }

    public BankAccount getResult() {
        return result;
    }
}
