package com.cinema.movies;

import com.cinema.seating.Seat;

public class MorningShow extends Showtime {
    public MorningShow(String id, String time, int rows, int cols, double basePrice) {
        super(id, time, rows, cols, basePrice);
    }

    @Override
    public double calculatePrice(Seat seat) {
        double price = getBasePrice() * 0.9; // 10% discount
        if (seat.isPremium()) price += 20;
        return price;
    }
}
