package com.pluralsight;

public class Employee {
    private int employeeId;
    private String name;
    private double hoursWorked;
    private double payRate;

    public Employee(int id, String name, double hoursWorked, double payRate) {
        this.employeeId = id;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    public double getGrossPay() {
        if (hoursWorked > 40.0) {
            double overtimeHours = hoursWorked - 40.0;
            double overtimePay = overtimeHours * (payRate * 1.5);
            double basePay = 40.0 * payRate;
        }
        return 0;
    }}
