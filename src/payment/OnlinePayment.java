package payment;

import java.util.UUID;

public abstract class OnlinePayment extends Payment {
    private String transactionId;

    public OnlinePayment() {

        this.transactionId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public String getTransactionId() { return transactionId; }
}
