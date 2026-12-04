package payment;

public abstract class Payment {
    protected double amount;

    public abstract boolean pay();

    public boolean pay(double amount) {
        this.amount = amount;
        return pay();
    }

    public double getAmount() { return amount; }
}
