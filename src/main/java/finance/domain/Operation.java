package finance.domain;

import java.time.LocalDateTime;

public class Operation extends BaseEntity {
    private FinanceOperationType type;
    private Long bankAccountId;
    private double amount;
    private LocalDateTime date;
    private String description;
    private Long categoryId;

    public Operation() {}

    public Operation(FinanceOperationType type, Long bankAccountId, double amount,
                     Long categoryId, String description) {
        this.type = type;
        this.bankAccountId = bankAccountId;
        this.amount = amount;
        this.categoryId = categoryId;
        this.description = description;
        this.date = LocalDateTime.now();
    }

    // Getters and Setters
    public FinanceOperationType getType() { return type; }
    public void setType(FinanceOperationType type) { this.type = type; }

    public Long getBankAccountId() { return bankAccountId; }
    public void setBankAccountId(Long bankAccountId) { this.bankAccountId = bankAccountId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}
