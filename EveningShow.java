package com.cinema.movies;

import com.cinema.seating.Seat;

public class EveningShow extends Showtime {
    public EveningShow(String id, String time, int rows, int cols, double basePrice) {
        super(id, time, rows, cols, basePrice);
    }

    @Override
    public double calculatePrice(Seat seat) {
        double price = getBasePrice() * 1.15; // 15% surcharge
        if (seat.isPremium()) price += 30;
        return price;
    }
}
