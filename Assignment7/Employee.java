/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testemployee;

/**
 *
 * @author proha
 */

public class Employee {

    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
        employeeName = "Unknown";
        employeeID = 0;
        salary = 0;
    }

    public Employee(String n, int id, double s) {
        employeeName = n;
        employeeID = id;
        salary = s;
    }

    public void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}
