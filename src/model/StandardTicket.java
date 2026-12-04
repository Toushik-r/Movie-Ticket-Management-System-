package model;

public class StandardTicket extends Ticket {

    public StandardTicket(int number, String seatNo, double basePrice) {

        super(number, seatNo, basePrice);
    }

    @Override
    public double getPrice() { return basePrice; }

    @Override
    public String getType() { return "Standard"; }
}
