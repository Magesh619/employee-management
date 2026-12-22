
package com.company.employee;

public class EmployeeApp {

    public static String getEmployeeDetails() {

        return "Employee ID: 101\n" +
               "Employee Name: Magesh\n" +
               "Department: Cloud Infrastructure\n" +
               "Designation: Cloud Support Engineer";
    }

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.println(getEmployeeDetails());

        System.out.println("================================");
        System.out.println("Application Started Successfully");
    }
}
