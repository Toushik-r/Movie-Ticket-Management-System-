package model;

public class Cashier extends Employee {
    private static final double COMMISSION_PER_TICKET = 5.0;
    private int ticketsSold;

    public Cashier(String name, int id, String contact, double salary) {
        super(name, id, contact, salary, "Cashier");
        this.ticketsSold = 0;
    }

    @Override
    public double calculatePay() { return salary + ticketsSold * COMMISSION_PER_TICKET; }


    public Booking sellTicket(Show show, int qty) {
        return sellTicket(show, qty, false);
    }

    public Booking sellTicket(Show show, int qty, boolean vip) {
        Booking booking = Booking.create(null, show, qty, vip);
        booking.setProcessedBy(this);
        ticketsSold += qty;
        return booking;
    }

    public int getTicketsSold() { return ticketsSold; }

    @Override
    public String getRole() { return "Cashier"; }
}
