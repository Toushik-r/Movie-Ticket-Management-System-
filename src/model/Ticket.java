package model;

public abstract class Ticket {
    private int number;
    private String seatNo;
    protected double basePrice;

    public Ticket(int number, String seatNo, double basePrice) {
        this.number = number;
        this.seatNo = seatNo;
        this.basePrice = basePrice;
    }

    public int getNumber() { return number; }
    public String getSeatNo() { return seatNo; }

    public abstract double getPrice();

    public abstract String getType();
}
