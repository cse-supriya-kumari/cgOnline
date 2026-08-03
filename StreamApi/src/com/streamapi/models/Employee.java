package com.streamapi.models;

public class Employee {
    public String name, department;
    public double salary;
    public String joiningDate; // format yyyy-MM-dd

    public Employee(String name, String department, double salary, String joiningDate) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return name + "(" + department + ", " + salary + ")";
    }
}
