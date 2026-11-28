package model;

import payment.Payment;

public class Cashier extends Employee {
    private static final double COMMISSION_PER_TICKET = 5.0;
    private int ticketsSold;

    public Cashier(String name, int id, String contact, double salary) {
        super(name, id, contact, salary, "Cashier");
        this.ticketsSold = 0;
    }

    @Override
    public double calculatePay() { return salary + ticketsSold * COMMISSION_PER_TICKET; }

    // Counter sale for a walk-in customer (customer = null)
    public Booking sellTicket(Show show, int qty) {
        return sellTicket(show, qty, false);
    }

    public Booking sellTicket(Show show, int qty, boolean vip) {
        Booking booking = Booking.create(null, show, qty, vip);
        booking.setProcessedBy(this);
        return booking;
    }


    public boolean completeSale(Booking booking, Payment payment) {
        booking.setPayment(payment);
        booking.confirm();
        if (booking.getStatus().equals("CONFIRMED")) {
            ticketsSold += booking.getTickets().size();
            return true;
        }
        return false;
    }

    public int getTicketsSold() { return ticketsSold; }

    @Override
    public String getRole() { return "Cashier"; }
}
