// finance/service/FinancialFacade.java
package finance.service;

import finance.domain.BankAccount;
import finance.domain.Category;
import finance.domain.FinanceOperationType;
import finance.domain.Operation;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FinancialFacade {
    private final BankAccountService accountService;
    private final CategoryService categoryService;
    private final OperationService operationService;

    public FinancialFacade(BankAccountService accountService,
                           CategoryService categoryService,
                           OperationService operationService) {
        this.accountService = accountService;
        this.categoryService = categoryService;
        this.operationService = operationService;
    }

    public BankAccount createAccount(String name, double initialBalance) {
        return accountService.createAccount(name, initialBalance);
    }

    public List<BankAccount> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    public Category createIncomeCategory(String name) {
        return categoryService.createCategory(FinanceOperationType.INCOME, name);
    }

    public Category createExpenseCategory(String name) {
        return categoryService.createCategory(FinanceOperationType.EXPENSE, name);
    }

    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    public Operation createIncomeOperation(Long accountId, double amount,
                                           Long categoryId, String description) {
        return operationService.createOperation(FinanceOperationType.INCOME,
                accountId, amount, categoryId, description);
    }

    public Operation createExpenseOperation(Long accountId, double amount,
                                            Long categoryId, String description) {
        return operationService.createOperation(FinanceOperationType.EXPENSE,
                accountId, amount, categoryId, description);
    }

    public List<Operation> getAccountOperations(Long accountId) {
        return operationService.getOperationsByAccount(accountId);
    }

    public List<Operation> getOperationsForPeriod(LocalDateTime start, LocalDateTime end) {
        return operationService.getOperationsByPeriod(start, end);
    }

    public void initializeUserData(String accountName) {
        BankAccount account = createAccount(accountName, 0);

        createIncomeCategory("Зарплата");
        createIncomeCategory("Кэшбэк");
        createExpenseCategory("Продукты");
        createExpenseCategory("Транспорт");
        createExpenseCategory("Развлечения");
    }
}
