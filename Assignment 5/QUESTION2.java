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

public class QUESTION2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char[][] board = new char[3][3];
        int xCount = 0, oCount = 0;

        System.out.print("Enter 9 cells (X or O): ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = in.next().charAt(0);
                if (board[i][j] == 'X') xCount++;
                else if (board[i][j] == 'O') oCount++;
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("X count: " + xCount);
        System.out.println("O count: " + oCount);

        boolean fullRowX = false;
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == 'X' && board[i][1] == 'X' && board[i][2] == 'X') {
                fullRowX = true;
                break;
            }
        }

        if (fullRowX) {
            System.out.println("X has a full row");
        } else {
            System.out.println("No full X row");
        }
    }
}
