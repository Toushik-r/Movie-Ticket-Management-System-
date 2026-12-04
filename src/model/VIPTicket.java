package model;

public class VIPTicket extends Ticket {
    private double serviceCharge;

    public VIPTicket(int number, String seatNo, double basePrice) {
        super(number, seatNo, basePrice);
        this.serviceCharge = 100.0;
    }

    @Override
    public double getPrice() { return basePrice * 1.5 + serviceCharge; }

    @Override
    public String getType() { return "VIP"; }
}
