package com.cinema.app;

import com.cinema.bookings.*;
import com.cinema.customers.Customer;
import com.cinema.io.DataStore;
import com.cinema.movies.*;
import com.cinema.seating.Seat;
import java.util.*;

public class Main {
    private static List<Movie> movies = new ArrayList<>();
    private static BookingManager bookingManager = new BookingManager();
    private static DataStore dataStore = new DataStore("movies.txt");

    public static void main(String[] args) {
        loadSampleData();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Cinema Booking ===");
            System.out.println("1. List movies");
            System.out.println("2. View showtimes & seatmap");
            System.out.println("3. Make booking");
            System.out.println("4. Cancel booking");
            System.out.println("5. Save & Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1": listMovies(); break;
                    case "2": viewShowtimeSeatMap(sc); break;
                    case "3": makeBookingFlow(sc); break;
                    case "4": cancelBookingFlow(sc); break;
                    case "5": saveAndExit(); running = false; break;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void listMovies() {
        System.out.println("Available movies:");
        for (Movie m : movies) System.out.println(m);
    }

    private static void viewShowtimeSeatMap(Scanner sc) {
        Movie m = pickMovie(sc);
        if (m == null) return;
        List<Showtime> sList = m.getShowtimes();
        for (int i = 0; i < sList.size(); i++) System.out.println((i+1) + ". " + sList.get(i));
        System.out.print("Choose showtime: ");
        int si = Integer.parseInt(sc.nextLine()) - 1;
        Showtime s = sList.get(si);
        System.out.println("Seat map (O=available, X=occupied):\n" + s.getSeatMap().display());
    }

    private static void makeBookingFlow(Scanner sc) throws Exception {
        Movie m = pickMovie(sc);
        if (m == null) return;
        List<Showtime> sList = m.getShowtimes();
        for (int i = 0; i < sList.size(); i++) System.out.println((i+1) + ". " + sList.get(i));
        System.out.print("Choose showtime: ");
        int si = Integer.parseInt(sc.nextLine()) - 1;
        Showtime s = sList.get(si);
        System.out.println(s.getSeatMap().display());
        System.out.print("Row: "); int r = Integer.parseInt(sc.nextLine());
        System.out.print("Col: "); int c = Integer.parseInt(sc.nextLine());
        Seat seat = s.getSeatMap().getSeat(r, c);
        System.out.print("Customer name: "); String name = sc.nextLine();
        System.out.print("Phone: "); String phone = sc.nextLine();
        Customer customer = new Customer(name, phone);
        Booking booking = bookingManager.makeBooking(s, seat, customer);
        System.out.println("Booked! Confirmation: " + booking.getConfirmationCode() + ", Price: " + booking.getPrice());
    }

    private static void cancelBookingFlow(Scanner sc) throws Exception {
        System.out.print("Enter confirmation code to cancel: ");
        String code = sc.nextLine().trim();
        bookingManager.cancelBooking(code);
        System.out.println("Cancelled booking " + code);
    }

    private static Movie pickMovie(Scanner sc) {
        if (movies.isEmpty()) { System.out.println("No movies loaded"); return null; }
        for (int i = 0; i < movies.size(); i++) System.out.println((i+1) + ". " + movies.get(i).getTitle());
        System.out.print("Choose movie: ");
        int mi = Integer.parseInt(sc.nextLine()) - 1;
        return movies.get(mi);
    }

    private static void saveAndExit() {
        try {
            dataStore.saveMovies(movies);
            System.out.println("Saved movies to disk.");
        } catch (Exception e) {
            System.out.println("Failed to save: " + e.getMessage());
        }
        System.out.println("Goodbye!");
    }

    private static void loadSampleData() {
        Movie m1 = new Movie("M1", "The Dawn", "2h 05m");
        Showtime sm1 = new MorningShow("S1", "09:30", 6, 8, 120);
        Showtime se1 = new EveningShow("S2", "19:00", 6, 8, 150);
        m1.addShowtime(sm1); m1.addShowtime(se1);

        Movie m2 = new Movie("M2", "Nightfall", "1h 55m");
        Showtime sm2 = new MorningShow("S3", "10:15", 6, 8, 110);
        Showtime se2 = new EveningShow("S4", "20:00", 6, 8, 140);
        m2.addShowtime(sm2); m2.addShowtime(se2);

        movies.add(m1);
        movies.add(m2);
    }
}

