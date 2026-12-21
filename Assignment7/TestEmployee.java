/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testemployee;

/**
 *
 * @author proha
 */

import java.util.Scanner;

public class TestEmployee {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {

            System.out.println("Enter employee name: ");
            String name = input.next();

            System.out.println("Enter employee ID: ");
            int id = input.nextInt();

            System.out.println("Enter salary: ");
            double salary = input.nextDouble();

            employees[i] = new Employee(name, id, salary);
        }

        employees[0].increaseSalary(10);

        for (int i = 0; i < n; i++) {

            System.out.println("Employee Name: " + employees[i].getEmployeeName());
            System.out.println("Employee ID: " + employees[i].getEmployeeID());
            System.out.println("Salary: " + employees[i].getSalary());
            System.out.println("High Salary: " + employees[i].isHighSalary());

        }
    }
}
