package model;

import service.TicketManager;

public class Manager extends Employee {
    private double bonus;
    private TicketManager ticketManager;

    public Manager(String name, int id, String contact, double salary,
                   double bonus, TicketManager ticketManager) {
        super(name, id, contact, salary, "Manager");
        this.bonus = bonus;
        this.ticketManager = ticketManager;
    }

    @Override
    public double calculatePay() { return salary + bonus; }

    public void addMovie(Movie movie) { ticketManager.addMovie(movie); }

    public void addShow(Show show) { ticketManager.addShow(show); }

    @Override
    public String getRole() { return "Manager"; }
}
