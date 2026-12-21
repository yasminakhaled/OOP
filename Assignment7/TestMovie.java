/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testmovie;

/**
 *
 * @author proha
 */

import java.util.Scanner;

public class TestMovie {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of movies: ");
        int n = input.nextInt();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter movie title: ");
            String title = input.next();

            System.out.print("Enter director: ");
            String director = input.next();

            System.out.print("Enter rating: ");
            double rating = input.nextDouble();

            movies[i] = new Movie(title, director, rating);
        }

        movies[0].updateRating(8.5);

        for (int i = 0; i < n; i++) {

            System.out.println("Movie Title: " + movies[i].getMovieTitle());
            System.out.println("Director: " + movies[i].getDirector());
            System.out.println("Rating: " + movies[i].getRating());
            System.out.println("Recommended: " + movies[i].isRecommended());

        }
    }
}
