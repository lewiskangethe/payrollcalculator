package com.pluralsight;

public class Employee {


private int employeeId;
private String name;
private float hoursWorked;
private float payRate;

public Employee(){
    this.employeeId=0;
    this.name="";
    this.hoursWorked=0;
    this.payRate=0;
}

    public Employee(int employeeId, float payRate, float hoursWorked, String name) {
        this.employeeId = employeeId;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public float getPayRate() {
        return payRate;
    }

    public void setPayRate(float payRate) {
        this.payRate = payRate;
    }

    public float getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(float hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrossPay(){
        double grossPay = this.hoursWorked * this.payRate;
        return grossPay;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Employee{");
        sb.append("employeeId=").append(employeeId);
        sb.append(", name='").append(name).append('\'');
        sb.append(", hoursWorked=").append(hoursWorked);
        sb.append(", payRate=").append(payRate);
        sb.append('}');
        return sb.toString();
    }
}
