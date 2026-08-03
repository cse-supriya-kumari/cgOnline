package com.streamapi;

import com.streamapi.models.Category;
import com.streamapi.models.Employee;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ComplexDataStructures {

    // 18.Flatten a Map<String, List<Integer>> into a list of all integers
    public static void q18_flattenMapOfListIntegers() {
        Map<String, List<Integer>> map = new LinkedHashMap<>();
        map.put("group1", List.of(1, 2, 3));
        map.put("group2", List.of(4, 5));
        map.put("group3", List.of(6, 7, 8));

        List<Integer> allIntegers = map.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println("18. All integers flattened: " + allIntegers);
    }

    // 19.Convert a nested Map<String, Map<String, Integer>> to a flat list of entries
    public static void q19_flattenNestedMap() {
        Map<String, Map<String, Integer>> nestedMap = new LinkedHashMap<>();
        Map<String, Integer> inner1 = new LinkedHashMap<>();
        inner1.put("x", 1);
        inner1.put("y", 2);
        Map<String, Integer> inner2 = new LinkedHashMap<>();
        inner2.put("p", 3);
        inner2.put("q", 4);
        nestedMap.put("outer1", inner1);
        nestedMap.put("outer2", inner2);

        List<String> flatEntries = nestedMap.entrySet().stream()
                .flatMap(outerEntry -> outerEntry.getValue().entrySet().stream()
                        .map(innerEntry -> outerEntry.getKey() + "." + innerEntry.getKey() + "=" + innerEntry.getValue()))
                .collect(Collectors.toList());

        System.out.println("19. Flattened nested map entries: " + flatEntries);
    }

    // 20.Group employees by department and then by salary range
    public static void q20_groupByDeptThenSalaryRange() {
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 40000, "2022-01-10"),
                new Employee("Bob", "IT", 60000, "2021-03-15"),
                new Employee("Charlie", "IT", 120000, "2018-07-01"),
                new Employee("David", "HR", 45000, "2019-11-20"),
                new Employee("Eva", "HR", 95000, "2023-05-05"),
                new Employee("Frank", "Finance", 150000, "2020-02-02")
        );

        Map<String, Map<String, List<Employee>>> grouped = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.groupingBy(ComplexDataStructures::salaryRange)
                ));

        System.out.println("20. Grouped by department then salary range:");
        grouped.forEach((dept, rangeMap) -> {
            System.out.println("    " + dept + ":");
            rangeMap.forEach((range, empList) ->
                    System.out.println("        " + range + " -> " + empList));
        });
    }

    private static String salaryRange(Employee e) {
        if (e.salary < 50000) return "<50000";
        else if (e.salary <= 100000) return "50000-100000";
        else return ">100000";
    }

    // 21.Flatten a tree structure (categories with subcategories)
    public static void q21_flattenTreeCategories() {
        Category electronics = new Category("Electronics", List.of(
                new Category("Mobiles", List.of(
                        new Category("Android", List.of()),
                        new Category("iOS", List.of())
                )),
                new Category("Laptops", List.of())
        ));

        Category clothing = new Category("Clothing", List.of(
                new Category("Men", List.of()),
                new Category("Women", List.of())
        ));

        List<Category> rootCategories = List.of(electronics, clothing);

        List<String> flatNames = rootCategories.stream()
                .flatMap(ComplexDataStructures::flattenCategory)
                .collect(Collectors.toList());

        System.out.println("21. Flattened category names: " + flatNames);
    }

    // recursive helper using flatMap
    private static Stream<String> flattenCategory(Category category) {
        return Stream.concat(
                Stream.of(category.name),
                category.subCategories.stream().flatMap(ComplexDataStructures::flattenCategory)
        );
    }

    // 22. Convert CSV data (List of String arrays) into objects and perform analysis
    public static void q22_csvToObjectsAndAnalyze() {
        // Simulated CSV rows: name, department, salary
        List<String[]> csvData = List.of(
                new String[]{"Alice", "IT", "60000"},
                new String[]{"Bob", "HR", "45000"},
                new String[]{"Charlie", "IT", "80000"},
                new String[]{"David", "Finance", "55000"},
                new String[]{"Eva", "HR", "50000"}
        );

        List<Employee> employees = csvData.stream()
                .map(row -> new Employee(row[0], row[1], Double.parseDouble(row[2]), "2022-01-01"))
                .collect(Collectors.toList());

        Map<String, Double> avgSalaryPerDept = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.averagingDouble(e -> e.salary)
                ));

        System.out.println("22. Parsed employees from CSV: " + employees);
        System.out.println("    Average salary per department: " + avgSalaryPerDept);
    }
}
