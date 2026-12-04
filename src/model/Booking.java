package model;

import payment.Payment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    private static int nextBookingId = 1001;
    private static int nextTicketNumber = 1;

    private int bookingId;
    private LocalDateTime bookingDate;
    private String status;      // PENDING, CONFIRMED, CANCELLED, FAILED
    private double totalAmount;

    private Customer customer;
    private Cashier processedBy;
    private Show show;
    private Payment payment;

    private List<Ticket> tickets = new ArrayList<>();

    private Booking(Customer customer, Show show) {
        this.bookingId = nextBookingId++;
        this.bookingDate = LocalDateTime.now();
        this.status = "PENDING";
        this.customer = customer;
        this.show = show;
    }

    public static Booking create(Customer customer, Show show, int qty, boolean vip) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Ticket quantity must be at least 1.");
        }
        if (show.getAvailableSeatCount() < qty) {
            throw new IllegalArgumentException("Not enough seats available. Seats left: "
                    + show.getAvailableSeatCount());
        }
        Booking booking = new Booking(customer, show);
        for (int i = 0; i < qty; i++) {
            String seat = show.reserveNextSeat();
            Ticket t = vip
                    ? new VIPTicket(nextTicketNumber++, seat, show.getBasePrice())
                    : new StandardTicket(nextTicketNumber++, seat, show.getBasePrice());
            booking.tickets.add(t);
        }
        booking.calculateTotal();
        return booking;
    }

    public double calculateTotal() {
        totalAmount = 0;
        for (Ticket t : tickets) {
            totalAmount += t.getPrice();
        }
        return totalAmount;
    }

    public void confirm() {
        if (payment == null) {
            throw new IllegalStateException("Please set a payment method first.");
        }
        if (payment.pay(totalAmount)) {
            status = "CONFIRMED";
        } else {
            status = "FAILED";
            releaseSeats();
        }
    }

    public void cancel() {
        if (status.equals("CANCELLED")) {
            throw new IllegalStateException("This booking has already been cancelled.");
        }
        if (status.equals("FAILED")) {
            throw new IllegalStateException("This booking failed at payment and cannot be cancelled.");
        }
        releaseSeats();
        status = "CANCELLED";
    }

    private void releaseSeats() {
        for (Ticket t : tickets) {
            show.releaseSeat(t.getSeatNo());
        }
    }

    public int getBookingId() { return bookingId; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
    public Customer getCustomer() { return customer; }
    public Show getShow() { return show; }
    public Payment getPayment() { return payment; }
    public List<Ticket> getTickets() { return tickets; }

    public void setPayment(Payment payment) { this.payment = payment; }
    public void setProcessedBy(Cashier cashier) { this.processedBy = cashier; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Booking #").append(bookingId)
          .append(" | ").append(show.getMovie().getTitle())
          .append(" | Customer: ").append(customer == null ? "Walk-in" : customer.getName())
          .append(" | Status: ").append(status)
          .append(" | Total: Tk ").append(totalAmount).append("\n");
        for (Ticket t : tickets) {
            sb.append("    Ticket ").append(t.getNumber())
              .append(" - Seat ").append(t.getSeatNo())
              .append(" - ").append(t.getType())
              .append(" - Tk ").append(t.getPrice()).append("\n");
        }
        return sb.toString();
    }
}
