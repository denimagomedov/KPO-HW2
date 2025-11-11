package finance.io;

import finance.domain.BankAccount;
import finance.domain.Category;
import finance.domain.Operation;
import org.springframework.stereotype.Component;
import java.util.StringJoiner;

@Component
public class CsvExportVisitor implements ExportVisitor {
    private final StringBuilder csvBuilder = new StringBuilder();

    @Override
    public void visit(BankAccount account) {
        StringJoiner joiner = new StringJoiner(",");
        joiner.add("ACCOUNT")
                .add(account.getId().toString())
                .add(account.getName())
                .add(String.valueOf(account.getBalance()));
        csvBuilder.append(joiner).append("\n");
    }

    @Override
    public void visit(Category category) {
        StringJoiner joiner = new StringJoiner(",");
        joiner.add("CATEGORY")
                .add(category.getId().toString())
                .add(category.getType().name())
                .add(category.getName());
        csvBuilder.append(joiner).append("\n");
    }

    @Override
    public void visit(Operation operation) {
        StringJoiner joiner = new StringJoiner(",");
        joiner.add("OPERATION")
                .add(operation.getId().toString())
                .add(operation.getType().name())
                .add(operation.getBankAccountId().toString())
                .add(String.valueOf(operation.getAmount()))
                .add(operation.getCategoryId().toString())
                .add(operation.getDate().toString())
                .add(operation.getDescription() != null ? operation.getDescription() : "");
        csvBuilder.append(joiner).append("\n");
    }

    @Override
    public String getResult() {
        return csvBuilder.toString();
    }
}
