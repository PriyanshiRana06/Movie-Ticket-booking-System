package com.cinema.seating;

public class Seat {
    private int row;
    private int col;
    private boolean occupied = false;
    private boolean premium = false;

    public Seat(int row, int col, boolean premium) {
        this.row = row;
        this.col = col;
        this.premium = premium;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
    public boolean isPremium() { return premium; }

    @Override
    public String toString() { return "R" + row + "C" + col + (premium ? "(P)" : ""); }
}
