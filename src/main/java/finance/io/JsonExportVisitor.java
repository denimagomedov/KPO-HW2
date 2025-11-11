package finance.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import finance.domain.BankAccount;
import finance.domain.Category;
import finance.domain.Operation;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class JsonExportVisitor implements ExportVisitor {
    private final List<BankAccount> accounts = new ArrayList<>();
    private final List<Category> categories = new ArrayList<>();
    private final List<Operation> operations = new ArrayList<>();
    private final ObjectMapper objectMapper;

    public JsonExportVisitor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void visit(BankAccount account) {
        accounts.add(account);
    }

    @Override
    public void visit(Category category) {
        categories.add(category);
    }

    @Override
    public void visit(Operation operation) {
        operations.add(operation);
    }

    @Override
    public String getResult() {
        try {
            ExportData data = new ExportData(accounts, categories, operations);
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось выполнить экспорт из JSON", e);
        }
    }

    public static class ExportData {
        public final List<BankAccount> accounts;
        public final List<Category> categories;
        public final List<Operation> operations;

        public ExportData(List<BankAccount> accounts, List<Category> categories, List<Operation> operations) {
            this.accounts = accounts;
            this.categories = categories;
            this.operations = operations;
        }
    }
}
