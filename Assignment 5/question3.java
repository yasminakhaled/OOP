/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment5;

/**
 *
 * @author proha
 */
import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] grid = new char[3][4];
        int vowelCount = 0;

        System.out.println("Enter 3 words (4 letters each):");
        for (int i = 0; i < 3; i++) {
            String word = scanner.next();
            for (int j = 0; j < 4; j++) {
                grid[i][j] = word.charAt(j);
                if ("aeiou".indexOf(grid[i][j]) != -1) {
                    vowelCount++;
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }

        String[] columns = new String[4];
        for (int j = 0; j < 4; j++) {
            columns[j] = "";
            for (int i = 0; i < 3; i++) {
                columns[j] += grid[i][j];
            }
        }

        System.out.print("Columns: ");
        for (String column : columns) {
            System.out.print(column + " ");
        }
        System.out.println();
        System.out.println("Vowels: " + vowelCount);
    }
}
