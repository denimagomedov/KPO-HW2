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
public abstract class DataImporter {
    protected final BankAccountService accountService;
    protected final CategoryService categoryService;
    protected final OperationService operationService;

    protected DataImporter(BankAccountService accountService,
                           CategoryService categoryService,
                           OperationService operationService) {
        this.accountService = accountService;
        this.categoryService = categoryService;
        this.operationService = operationService;
    }

    public final void importData(String filePath) {
        System.out.println("Начинаем импорт из: " + filePath);

        try {
            String content = readFile(filePath);

            ImportData data = parseData(content);

            saveData(data);

            System.out.println("Данные успешно импортированы");
        } catch (Exception e) {
            System.err.println("Импорт не удался: " + e.getMessage());
            throw new RuntimeException("Импорт не удался", e);
        }
    }

    protected abstract String readFile(String filePath);
    protected abstract ImportData parseData(String content);

    private void saveData(ImportData data) {
        for (BankAccount account : data.getAccounts()) {
            accountService.createAccount(account.getName(), account.getBalance());
        }

        for (Category category : data.getCategories()) {
            categoryService.createCategory(category.getType(), category.getName());
        }

        for (Operation operation : data.getOperations()) {
            operationService.createOperation(
                    operation.getType(),
                    operation.getBankAccountId(),
                    operation.getAmount(),
                    operation.getCategoryId(),
                    operation.getDescription()
            );
        }
    }

    public static class ImportData {
        private List<BankAccount> accounts;
        private List<Category> categories;
        private List<Operation> operations;

        public ImportData() {}

        public ImportData(List<BankAccount> accounts, List<Category> categories, List<Operation> operations) {
            this.accounts = accounts;
            this.categories = categories;
            this.operations = operations;
        }

        public List<BankAccount> getAccounts() { return accounts; }
        public void setAccounts(List<BankAccount> accounts) { this.accounts = accounts; }

        public List<Category> getCategories() { return categories; }
        public void setCategories(List<Category> categories) { this.categories = categories; }

        public List<Operation> getOperations() { return operations; }
        public void setOperations(List<Operation> operations) { this.operations = operations; }
    }
}
