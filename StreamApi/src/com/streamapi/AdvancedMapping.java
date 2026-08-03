package com.streamapi;

import com.streamapi.models.Employee;
import com.streamapi.models.Product;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AdvancedMapping {

    // 1.Extract names of employees earning more than average salary
    public static void q1_employeesAboveAverageSalary() {
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 60000, "2022-01-10"),
                new Employee("Bob", "HR", 45000, "2021-03-15"),
                new Employee("Charlie", "IT", 80000, "2020-07-01"),
                new Employee("David", "Finance", 55000, "2019-11-20"),
                new Employee("Eva", "HR", 50000, "2023-05-05")
        );

        double avgSalary = employees.stream()
                .mapToDouble(e -> e.salary)
                .average()
                .orElse(0);

        List<String> aboveAverage = employees.stream()
                .filter(e -> e.salary > avgSalary)
                .map(e -> e.name)
                .collect(Collectors.toList());

        System.out.println("1. Average salary = " + avgSalary);
        System.out.println("   Employees above average: " + aboveAverage);
    }

    // 2.Length of the longest string in a list
    public static void q2_longestStringLength() {
        List<String> strings = List.of("apple", "banana", "kiwi", "watermelon", "fig");

        int maxLength = strings.stream()
                .mapToInt(String::length)
                .max()
                .orElse(0);

        System.out.println("2. Longest string length = " + maxLength);
    }

    // 3.Convert a list of strings to a map (string -> length)
    public static void q3_stringToLengthMap() {
        List<String> strings = List.of("apple", "banana", "kiwi", "fig");

        Map<String, Integer> map = strings.stream()
                .collect(Collectors.toMap(s -> s, String::length));

        System.out.println("3. String -> length map: " + map);
    }

    // 4.Convert a list of products to a map (product name -> price)
    public static void q4_productToPriceMap() {
        List<Product> products = List.of(
                new Product("Laptop", 55000),
                new Product("Mouse", 500),
                new Product("Keyboard", 1200)
        );

        Map<String, Double> map = products.stream()
                .collect(Collectors.toMap(p -> p.name, p -> p.price));

        System.out.println("4. Product -> price map: " + map);
    }

    // 5.Transform a list of employees to a list of their departments (unique)
    public static void q5_uniqueDepartments() {
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 60000, "2022-01-10"),
                new Employee("Bob", "HR", 45000, "2021-03-15"),
                new Employee("Charlie", "IT", 80000, "2020-07-01"),
                new Employee("David", "Finance", 55000, "2019-11-20")
        );

        List<String> departments = employees.stream()
                .map(e -> e.department)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("5. Unique departments: " + departments);
    }
}
