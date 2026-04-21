package com.pluralsight.model;

public class Employee {
    private int employeeId;
    private String name;
    private double hoursWorked;
    private double payRate;
    private double grossPay;
    public Employee(int employeeId, String name, double hoursWorked, double payRate) {
        this.employeeId = employeeId;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
        this.grossPay = getGrossPay();
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }

    public double getGrossPay() {
        if (hoursWorked > 40) {
            grossPay = 40 * payRate;
            grossPay += (hoursWorked - 40) * (payRate * 1.5);
            return grossPay;
        } else {
            return hoursWorked * payRate;
        }
    }
    @Override
    public String toString(){
        return String.format("%d|%s|%.2f", employeeId, name, grossPay);
    }

}
