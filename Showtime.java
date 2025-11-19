package com.cinema.movies;

import com.cinema.seating.Seat;
import com.cinema.seating.SeatMap;

public abstract class Showtime {
    private String id;
    private String time;
    private SeatMap seatMap;
    private double basePrice;

    public Showtime(String id, String time, int rows, int cols, double basePrice) {
        this.id = id;
        this.time = time;
        this.seatMap = new SeatMap(rows, cols);
        this.basePrice = basePrice;
    }

    public String getId() { return id; }
    public String getTime() { return time; }
    public SeatMap getSeatMap() { return seatMap; }
    public double getBasePrice() { return basePrice; }

    // Polymorphic price calculation
    public abstract double calculatePrice(Seat seat);

    @Override
    public String toString() {
        return id + " @ " + time + " (Base: " + basePrice + ")";
    }
}
