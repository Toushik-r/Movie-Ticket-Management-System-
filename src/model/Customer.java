package model;

public class Customer extends Person {

    public Customer(String name, int id, String contact) {
        super(name, id, contact);
    }


    public Booking bookTicket(Show show) {
        return bookTicket(show, 1);
    }


    public Booking bookTicket(Show show, int qty) {
        return Booking.create(this, show, qty, false);
    }


    public Booking bookTicket(Show show, int qty, boolean vip) {
        return Booking.create(this, show, qty, vip);
    }

    public void cancelBooking(Booking booking) {
        if (booking.getCustomer() != this) {
            throw new IllegalArgumentException("This booking does not belong to you.");
        }
        booking.cancel();
    }

    @Override
    public String getRole() { return "Customer"; }
}
