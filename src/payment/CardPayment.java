package payment;

public class CardPayment extends OnlinePayment {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay() {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            System.out.println("Invalid card number (must be 16 digits).");
            return false;
        }
        String last4 = cardNumber.substring(12);
        System.out.println("Card (**** " + last4 + ") charged Tk " + amount
                + ". Transaction ID: " + getTransactionId());
        return true;
    }
}
