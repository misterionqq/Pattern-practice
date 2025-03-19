package ede.hse.sd.operation;

import java.time.LocalDate;

public class Operation {
    private final String id;
    private final OperationType type;
    private final String bankAccountId;
    private double amount;
    private final LocalDate date;
    private String description;
    private final String categoryId;

    public Operation(String id, OperationType type, String bankAccountId,
                     double amount, LocalDate date, String description, String categoryId) {
        this.id = id;
        this.type = type;
        this.bankAccountId = bankAccountId;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.categoryId = categoryId;
    }

    public String getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public String getBankAccountId() {
        return bankAccountId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategoryId() {
        return categoryId;
    }

    @Override
    public String toString() {
        return "Operation{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", bankAccountId='" + bankAccountId + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                ", description='" + description + '\'' +
                ", categoryId='" + categoryId + '\'' +
                '}';
    }
}