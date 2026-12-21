/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.university;

/**
 *
 * @author proha
 */

public class Lecturer extends Employee {
    private final String specialization;
    private final int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary,
                    String specialization, int numberOfCourses) {
        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (numberOfCourses * 1000);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Number of Courses: " + numberOfCourses);
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization +
               ", Courses: " + numberOfCourses;
    }
}
