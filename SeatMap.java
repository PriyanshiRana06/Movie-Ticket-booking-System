package com.cinema.seating;

public class SeatMap {
    private Seat[][] seats;
    private int rows;
    private int cols;

    public SeatMap(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        seats = new Seat[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                boolean premium = (r < 2); // first 2 rows = premium
                seats[r][c] = new Seat(r + 1, c + 1, premium);
            }
        }
    }

    public Seat getSeat(int row, int col) throws IndexOutOfBoundsException {
        if (row < 1 || row > rows || col < 1 || col > cols)
            throw new IndexOutOfBoundsException("Invalid seat coordinates");
        return seats[row - 1][col - 1];
    }

    public String display() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                sb.append(seats[r][c].isOccupied() ? "[X]" : "[O]");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
