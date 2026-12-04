package payment;

public class CashPayment extends Payment {

    @Override
    public boolean pay() {
        if (amount <= 0) {
            return false;
        }
        System.out.println("Cash payment of Tk " + amount + " received.");
        return true;
    }
}
