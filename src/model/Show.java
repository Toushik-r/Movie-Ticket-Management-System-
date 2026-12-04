package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class Show {
    private static int nextId = 1;

    private int showId;
    private Movie movie;
    private Theater theater;
    private LocalDateTime showTime;
    private double basePrice;
    private Set<String> bookedSeats = new HashSet<>();

    public Show(Movie movie, Theater theater, LocalDateTime showTime, double basePrice) {
        this.showId = nextId++;
        this.movie = movie;
        this.theater = theater;
        this.showTime = showTime;
        this.basePrice = basePrice;
    }

    public int getShowId() { return showId; }
    public Movie getMovie() { return movie; }
    public Theater getTheater() { return theater; }
    public LocalDateTime getShowTime() { return showTime; }
    public double getBasePrice() { return basePrice; }

    public boolean isSeatAvailable(String seat) {
        return !bookedSeats.contains(seat);
    }

    public int getAvailableSeatCount() {
        return theater.getCapacity() - bookedSeats.size();
    }


    public String reserveNextSeat() {
        for (int i = 1; i <= theater.getCapacity(); i++) {
            String seat = "S" + i;
            if (isSeatAvailable(seat)) {
                bookedSeats.add(seat);
                return seat;
            }
        }
        throw new IllegalStateException("No seats are available.");
    }

    public void releaseSeat(String seat) {
        bookedSeats.remove(seat);
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd MMM, hh:mm a");
        return "Show #" + showId + " | " + movie.getTitle()
                + " | Hall " + theater.getHallNumber()
                + " | " + showTime.format(f)
                + " | Tk " + basePrice
                + " | Seats left: " + getAvailableSeatCount();
    }
}
