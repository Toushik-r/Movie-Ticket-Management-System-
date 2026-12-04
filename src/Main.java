import model.*;
import payment.*;
import service.TicketManager;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final TicketManager tm = new TicketManager();
    private static Manager manager;
    private static Cashier cashier;
    private static Customer customer;

    public static void main(String[] args) {
        seedData();

        System.out.println("=== Movie Ticket Management System ===");
        System.out.print("Your name: ");
        String name = sc.nextLine().trim();
        System.out.print("Contact number: ");
        String contact = sc.nextLine().trim();
        customer = new Customer(name, 1, contact);
        System.out.println("Welcome, " + customer.getName() + "!");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Option: ");
            switch (choice) {
                case 1 -> listShows();
                case 2 -> bookAsCustomer();
                case 3 -> sellAtCounter();
                case 4 -> listBookings();
                case 5 -> cancelBooking();
                case 6 -> managerAddMovieAndShow();
                case 7 -> showStaffPay();
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Thank you!");
    }

    private static void seedData() {
        manager = new Manager("Rahim", 101, "01711111111", 50000, 10000, tm);
        cashier = new Cashier("Karim", 102, "01822222222", 20000);

        Movie m1 = new Movie("Inception", "Sci-Fi", 148);
        Movie m2 = new Movie("Hawa", "Drama", 130);
        manager.addMovie(m1);
        manager.addMovie(m2);

        manager.addShow(new Show(m1, new Theater(1, 10), LocalDateTime.now().plusHours(3), 400));
        manager.addShow(new Show(m2, new Theater(2, 8), LocalDateTime.now().plusHours(5), 300));
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. View shows");
        System.out.println("2. Book tickets (Customer)");
        System.out.println("3. Sell tickets at counter (Cashier)");
        System.out.println("4. View all bookings");
        System.out.println("5. Cancel a booking");
        System.out.println("6. Add movie and show (Manager)");
        System.out.println("7. View staff pay");
        System.out.println("0. Exit");
    }

    private static void listShows() {
        System.out.println();
        for (Show s : tm.getShows()) {
            System.out.println(s);
        }
    }

    private static Show chooseShow() {
        listShows();
        int id = readInt("Show ID: ");
        Show show = tm.findShow(id);
        if (show == null) {
            System.out.println("Show not found.");
        }
        return show;
    }

    private static Payment choosePayment() {
        System.out.println("Payment method: 1. Cash  2. Card  3. Mobile");
        int p = readInt("Option: ");
        switch (p) {
            case 2:
                System.out.print("Card number (16 digits): ");
                return new CardPayment(sc.nextLine().trim());
            case 3:
                System.out.print("Wallet number (01XXXXXXXXX): ");
                return new MobilePayment(sc.nextLine().trim());
            default:
                return new CashPayment();
        }
    }

    private static boolean askVip() {
        System.out.print("VIP ticket? (y/n): ");
        return sc.nextLine().trim().equalsIgnoreCase("y");
    }

    private static void bookAsCustomer() {
        Show show = chooseShow();
        if (show == null) return;
        int qty = readInt("Number of tickets: ");
        boolean vip = askVip();
        try {
            Booking booking = customer.bookTicket(show, qty, vip);
            finishBooking(booking);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void sellAtCounter() {
        Show show = chooseShow();
        if (show == null) return;
        int qty = readInt("Number of tickets: ");
        boolean vip = askVip();
        try {
            Booking booking = cashier.sellTicket(show, qty, vip);
            System.out.println("Total: Tk " + booking.getTotalAmount());
            boolean ok = cashier.completeSale(booking, choosePayment());
            tm.addBooking(booking);
            System.out.println("\n" + booking);
            if (!ok) {
                System.out.println("Payment failed. The sale was not counted.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void finishBooking(Booking booking) {
        System.out.println("Total: Tk " + booking.getTotalAmount());
        booking.setPayment(choosePayment());
        booking.confirm();
        tm.addBooking(booking);
        System.out.println("\n" + booking);
    }

    private static void listBookings() {
        if (tm.getBookings().isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }
        for (Booking b : tm.getBookings()) {
            System.out.println(b);
        }
    }

    private static void cancelBooking() {
        int id = readInt("Booking ID: ");
        Booking b = tm.findBooking(id);
        if (b == null) {
            System.out.println("Booking not found.");
            return;
        }
        try {
            if (b.getCustomer() == null) {
                b.cancel();
            } else {
                customer.cancelBooking(b);
            }
            System.out.println("Booking #" + id + " has been cancelled.");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void managerAddMovieAndShow() {
        System.out.print("Movie title: ");
        String title = sc.nextLine().trim();
        System.out.print("Genre: ");
        String genre = sc.nextLine().trim();
        int duration = readInt("Duration (minutes): ");
        Movie movie = new Movie(title, genre, duration);
        manager.addMovie(movie);

        int hall = readInt("Hall number: ");
        int capacity = readInt("Hall capacity: ");
        int hours = readInt("Show starts in how many hours: ");
        double price = readInt("Base price (Tk): ");
        manager.addShow(new Show(movie, new Theater(hall, capacity),
                LocalDateTime.now().plusHours(hours), price));
        System.out.println("Movie and show added.");
    }

    private static void showStaffPay() {
        // Polymorphism: Employee references, but each object's own calculatePay() runs
        Employee[] staff = { manager, cashier };
        for (Employee e : staff) {
            System.out.println(e.getRole() + " " + e.getName()
                    + " -> Pay: Tk " + e.calculatePay());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
