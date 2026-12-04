package service;

import model.Booking;
import model.Movie;
import model.Show;

import java.util.ArrayList;
import java.util.List;

public class TicketManager {
    private List<Movie> movies = new ArrayList<>();
    private List<Show> shows = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addMovie(Movie movie) { movies.add(movie); }

    public void addShow(Show show) { shows.add(show); }

    public void addBooking(Booking booking) { bookings.add(booking); }

    public Movie searchMovie(String title) {
        for (Movie m : movies) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                return m;
            }
        }
        return null;
    }

    public Show findShow(int showId) {
        for (Show s : shows) {
            if (s.getShowId() == showId) return s;
        }
        return null;
    }

    public Booking findBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) return b;
        }
        return null;
    }

    public int getAvailableSeats(Show show) {
        return show.getAvailableSeatCount();
    }

    public List<Movie> getMovies() { return movies; }
    public List<Show> getShows() { return shows; }
    public List<Booking> getBookings() { return bookings; }
}
