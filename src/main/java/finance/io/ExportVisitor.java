package finance.io;

import finance.domain.BankAccount;
import finance.domain.Category;
import finance.domain.Operation;

public interface ExportVisitor {
    void visit(BankAccount account);
    void visit(Category category);
    void visit(Operation operation);
    String getResult();
}
