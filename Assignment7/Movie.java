/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testmovie;

/**
 *
 * @author proha
 */

public class Movie {

    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        movieTitle = "Unknown";
        director = "Unknown";
        rating = 0;
    }

    public Movie(String t, String d, double r) {
        movieTitle = t;
        director = d;
        rating = r;
    }

    public void updateRating(double newRating) {
        rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}
