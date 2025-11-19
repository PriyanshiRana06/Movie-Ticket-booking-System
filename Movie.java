package com.cinema.movies;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private String id;
    private String title;
    private String duration; // e.g., "2h 10m"
    private List<Showtime> showtimes = new ArrayList<>();

    public Movie(String id, String title, String duration) {
        this.id = id;
        this.title = title;
        this.duration = duration;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDuration() { return duration; }

    public void addShowtime(Showtime s) { showtimes.add(s); }
    public List<Showtime> getShowtimes() { return showtimes; }

    @Override
    public String toString() {
        return id + ": " + title + " (" + duration + ")";
    }
}
