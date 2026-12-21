/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.university;

/**
 *
 * @author proha
 */

public class AdministrativeEmployee extends Employee {
    private final String department;
    private final int workingHours;

    public AdministrativeEmployee(int employeeId, String name,
                                   double basicSalary, String department,
                                   int workingHours) {
        super(employeeId, name, basicSalary);
        this.department = department;
        this.workingHours = workingHours;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (workingHours * 50);
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Working Hours: " + workingHours);
    }

    @Override
    public String toString() {
        return super.toString() + ", Department: " + department +
               ", Working Hours: " + workingHours;
    }
}
