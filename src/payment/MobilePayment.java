package payment;

public class MobilePayment extends OnlinePayment {
    private String walletNumber;

    public MobilePayment(String walletNumber) {

        this.walletNumber = walletNumber;
    }

    @Override
    public boolean pay() {
        if (walletNumber == null || !walletNumber.matches("01\\d{9}")) {
            System.out.println("Invalid wallet number (must be 11 digits: 01XXXXXXXXX).");
            return false;
        }
        System.out.println("Mobile wallet (" + walletNumber + ") charged Tk " + amount
                + ". Transaction ID: " + getTransactionId());
        return true;
    }
}
