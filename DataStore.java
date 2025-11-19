package com.cinema.io;

import com.cinema.movies.Movie;
import java.io.*;
import java.util.*;

public class DataStore {
    private File moviesFile;

    public DataStore(String path) {
        this.moviesFile = new File(path);
    }

    public void saveMovies(List<Movie> movies) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(moviesFile))) {
            for (Movie m : movies) {
                bw.write(m.getId() + "|" + m.getTitle() + "|" + m.getDuration());
                bw.newLine();
                bw.write("ENDMOVIE\n");
            }
        }
    }

    public List<Movie> loadMovies() throws IOException {
        List<Movie> movies = new ArrayList<>();
        if (!moviesFile.exists()) return movies;
        try (BufferedReader br = new BufferedReader(new FileReader(moviesFile))) {
            String line;
            Movie current = null;
            while ((line = br.readLine()) != null) {
                if (line.equals("ENDMOVIE")) {
                    if (current != null) movies.add(current);
                } else {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 3) current = new Movie(parts[0], parts[1], parts[2]);
                }
            }
        }
        return movies;
    }
}
