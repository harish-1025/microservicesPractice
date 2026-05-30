package com.example.movie_catalog_service.models;

public class Movie {

    private String movieId;
    private String movieName;
    private String description;

    public Movie() {}

    public Movie(String movieId, String movieName, String description) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.description = description;
    }

    public String getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getDescription() {
        return description;
    }
}