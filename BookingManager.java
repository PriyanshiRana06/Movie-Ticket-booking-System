package com.cinema.bookings;

import com.cinema.customers.Customer;
import com.cinema.movies.Showtime;
import com.cinema.seating.Seat;
import java.util.*;

public class BookingManager {
    private Map<String, Booking> bookings = new HashMap<>();

    public Booking makeBooking(Showtime showtime, Seat seat, Customer customer) throws Exception {
        if (seat.isOccupied()) throw new SeatOccupiedException("Seat already booked: " + seat);
        double price = showtime.calculatePrice(seat);
        String code = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Booking booking = new Booking(code, showtime, seat, customer, price);
        seat.setOccupied(true);
        bookings.put(code, booking);
        return booking;
    }

    public Booking cancelBooking(String confirmationCode) throws Exception {
        Booking b = bookings.remove(confirmationCode);
        if (b == null) throw new BookingNotFoundException("Booking not found: " + confirmationCode);
        b.getSeat().setOccupied(false);
        return b;
    }

    public static class SeatOccupiedException extends Exception { public SeatOccupiedException(String m) { super(m); } }
    public static class BookingNotFoundException extends Exception { public BookingNotFoundException(String m) { super(m); } }
}
