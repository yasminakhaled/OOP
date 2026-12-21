/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment4;

/**
 *
 * @author proha
 */


import java.util.Scanner;

public class Q2a4 {

    public static double coneVolume(double dValue, double hValue) {
        double r = dValue / 2;
        return (1.0 / 3.0) * Math.PI * Math.pow(r, 2) * hValue;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter diameter: ");
        double diameter = scanner.nextDouble();
        
        System.out.print("Enter height: ");
        double height = scanner.nextDouble();
        
        double volume = coneVolume(diameter, height);
        System.out.printf("Volume: %.2f%n", volume);
        
      
    }
}
