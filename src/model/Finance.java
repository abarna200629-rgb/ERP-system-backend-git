package model;

public class Finance {

    private int financeId;
    private String description;
    private double amount;
    private double tax;

    public Finance() {
    }

    public Finance(int financeId,
                   String description,
                   double amount,
                   double tax) {

        this.financeId = financeId;
        this.description = description;
        this.amount = amount;
        this.tax = tax;
    }

    public int getFinanceId() {
        return financeId;
    }

    public void setFinanceId(int financeId) {
        this.financeId = financeId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }
}