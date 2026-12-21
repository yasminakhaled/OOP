/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.university;

/**
 *
 * @author proha
 */

public class University {
    public static void main(String[] args) {

        Lecturer l = new Lecturer(1, "Ahmed", 10000, "Computer Science", 3);

        AdministrativeEmployee a = new AdministrativeEmployee(
                2, "Omar", 5000, "HR", 40);

        l.displayInfo();
        System.out.println("Salary: " + l.calculateSalary());

        System.out.println();

        a.displayInfo();
        System.out.println("Salary: " + a.calculateSalary());

        System.out.println();

        System.out.println("Lecturer Salary with Bonus: " +
                l.calculateSalary(500));

        System.out.println("Admin Salary with Bonus: " +
                a.calculateSalary(300));

        System.out.println();

        System.out.println(l);
        System.out.println(a);

        Employee e = new Lecturer(3, "Ali", 8000, "Math", 2);

        System.out.println("Polymorphism Salary: " + e.calculateSalary());
    }
}
