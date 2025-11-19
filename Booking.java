package com.cinema.bookings;

import com.cinema.customers.Customer;
import com.cinema.movies.Showtime;
import com.cinema.seating.Seat;
import java.time.LocalDateTime;

public class Booking {
    private String confirmationCode;
    private Showtime showtime;
    private Seat seat;
    private Customer customer;
    private double price;
    private LocalDateTime timestamp;

    public Booking(String confirmationCode, Showtime showtime, Seat seat, Customer customer, double price) {
        this.confirmationCode = confirmationCode;
        this.showtime = showtime;
        this.seat = seat;
        this.customer = customer;
        this.price = price;
        this.timestamp = LocalDateTime.now();
    }

    public String getConfirmationCode() { return confirmationCode; }
    public Showtime getShowtime() { return showtime; }
    public Seat getSeat() { return seat; }
    public Customer getCustomer() { return customer; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Booking[code=" + confirmationCode + ", movieShow=" + showtime.getId() +
               ", seat=" + seat + ", customer=" + customer.getName() + ", price=" + price + "]";
    }
}
