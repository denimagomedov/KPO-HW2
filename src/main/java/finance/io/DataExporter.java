package finance.io;

import finance.domain.BankAccount;
import finance.domain.Category;
import finance.domain.Operation;
import finance.service.BankAccountService;
import finance.service.CategoryService;
import finance.service.OperationService;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataExporter {
    private final BankAccountService accountService;
    private final CategoryService categoryService;
    private final OperationService operationService;

    public DataExporter(BankAccountService accountService,
                        CategoryService categoryService,
                        OperationService operationService) {
        this.accountService = accountService;
        this.categoryService = categoryService;
        this.operationService = operationService;
    }

    public String exportData(ExportVisitor visitor) {
        List<BankAccount> accounts = accountService.getAllAccounts();
        for (BankAccount account : accounts) {
            visitor.visit(account);
        }

        List<Category> categories = categoryService.getAllCategories();
        for (Category category : categories) {
            visitor.visit(category);
        }

        List<Operation> operations = operationService.getAllOperations();
        for (Operation operation : operations) {
            visitor.visit(operation);
        }

        return visitor.getResult();
    }
}
