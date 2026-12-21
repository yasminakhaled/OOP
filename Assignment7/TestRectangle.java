/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testrectangle;

/**
 *
 * @author proha
 */

import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double l = input.nextDouble();

        System.out.print("Enter width: ");
        double w = input.nextDouble();

        Rectangle r = new Rectangle(l, w);

        System.out.println("Length: " + r.getLength());
        System.out.println("Width: " + r.getWidth());

        System.out.println("Area: " + r.calculateArea());

        System.out.println("Is Square: " + r.isSquare());
    }
}
