package finance.domain;

public class Category extends BaseEntity {
    private FinanceOperationType type;
    private String name;

    public Category() {}

    public Category(FinanceOperationType type, String name) {
        this.type = type;
        this.name = name;
    }

    // Getters and Setters
    public FinanceOperationType getType() { return type; }
    public void setType(FinanceOperationType type) { this.type = type; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
