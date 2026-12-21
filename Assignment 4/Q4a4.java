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

public class Q4a4 {

    public static String maskEmail(String email) {
        email = email.trim();
        int atIndex = email.indexOf('@');
        if (atIndex == -1) {
            return "Invalid Email";
        }
        
        String username = email.substring(0, atIndex);
        String domain = email.substring(atIndex).toLowerCase();
        
        if (username.length() <= 2) {
            return username + domain;
        }
        
        StringBuilder maskedUsername = new StringBuilder(username.substring(0, 2));
        for (int i = 2; i < username.length(); i++) {
            maskedUsername.append('*');
        }
        
        return maskedUsername.toString() + domain;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an email: ");
        String email = scanner.nextLine();
        System.out.println(maskEmail(email));
    }
}
