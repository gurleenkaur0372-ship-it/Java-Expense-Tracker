package java_expense_tracker;

import java.io.Serializable;

public class Expense implements Serializable {

    private static final long serialVersionUID = 1L;

    private double amount;
    private String description;
    private String Date;
    private String Category;

    public Expense(double amount, String description, String Date, String Category) {

        this.amount = amount;
        this.Date = Date;
        this.description = description;
        this.Category = Category;
    }

    public double getAmount() {
        return amount;
    }

    public String getdes() {
        return description;
    }

    public String getDate() {
        return Date;
    }

    public String getCategory() {
        return Category;
    }

    public void setAmount(double a) {
        amount = a;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }
}