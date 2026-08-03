package com.streamapi;

import com.streamapi.models.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RealWorldScenarios {

    // 13. Shopping Cart: total amount spent by each customer
    public static void q13_shoppingCartTotalPerCustomer() {
        List<Order> orders = List.of(
                new Order("Alice", List.of(new Item("Pen", 10), new Item("Book", 100))),
                new Order("Bob", List.of(new Item("Bag", 500), new Item("Pen", 10))),
                new Order("Alice", List.of(new Item("Notebook", 50)))
        );

        Map<String, Double> totalPerCustomer = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.customerName,
                        Collectors.summingDouble(o -> o.items.stream().mapToDouble(i -> i.price).sum())
                ));

        System.out.println("13. Total spent per customer: " + totalPerCustomer);
    }

    // 14. Library System: most published genre and author with most books
    public static void q14_libraryMostPublishedGenreAndTopAuthor() {
        List<Book> books = List.of(
                new Book("Book1", "AuthorA", 2015, "Fiction"),
                new Book("Book2", "AuthorB", 2018, "Fiction"),
                new Book("Book3", "AuthorA", 2019, "Sci-Fi"),
                new Book("Book4", "AuthorC", 2020, "Fiction"),
                new Book("Book5", "AuthorA", 2021, "Sci-Fi"),
                new Book("Book6", "AuthorB", 2016, "History")
        );

        Map<String, Long> genreCounts = books.stream()
                .collect(Collectors.groupingBy(b -> b.genre, Collectors.counting()));

        String mostPublishedGenre = genreCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        Map<String, Long> authorCounts = books.stream()
                .collect(Collectors.groupingBy(b -> b.author, Collectors.counting()));

        String topAuthor = authorCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        System.out.println("14. Genre counts: " + genreCounts);
        System.out.println("    Most published genre: " + mostPublishedGenre);
        System.out.println("    Author counts: " + authorCounts);
        System.out.println("    Author with most books: " + topAuthor);
    }

    // 15. Employee Analysis: department-wise average salary of employees hired in last 5 years
    public static void q15_deptWiseAvgSalaryLast5Years() {
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 60000, "2022-01-10"),
                new Employee("Bob", "HR", 45000, "2021-03-15"),
                new Employee("Charlie", "IT", 80000, "2018-07-01"),
                new Employee("David", "Finance", 55000, "2023-11-20"),
                new Employee("Eva", "HR", 50000, "2019-05-05"),
                new Employee("Frank", "IT", 70000, "2024-02-02")
        );

        int currentYear = 2026; // reference "today"
        int cutoffYear = currentYear - 5;

        Map<String, Double> deptAvgSalary = employees.stream()
                .filter(e -> Integer.parseInt(e.joiningDate.substring(0, 4)) >= cutoffYear)
                .collect(Collectors.groupingBy(
                        e -> e.department,
                        Collectors.averagingDouble(e -> e.salary)
                ));

        System.out.println("15. Dept-wise avg salary (hired in last 5 years, cutoff year " + cutoffYear + "): "
                + deptAvgSalary);
    }

    // 16. Student Report: percentage and rank
    public static void q16_studentPercentageAndRank() {
        List<Student> students = List.of(
                new Student("Alice", new int[]{90, 85, 88, 92, 95}),
                new Student("Bob", new int[]{70, 65, 80, 75, 60}),
                new Student("Charlie", new int[]{99, 98, 97, 96, 95}),
                new Student("David", new int[]{50, 55, 60, 65, 70})
        );

        List<Student> sorted = students.stream()
                .sorted(Comparator.comparingDouble(Student::percentage).reversed())
                .collect(Collectors.toList());

        System.out.println("16. Student report (Name, Percentage, Rank):");
        for (int i = 0; i < sorted.size(); i++) {
            Student s = sorted.get(i);
            System.out.printf("    %d) %s - %.2f%%%n", (i + 1), s.name, s.percentage());
        }
    }

    // 17. Hotel Booking: most popular room type and total revenue per room type
    public static void q17_hotelMostPopularRoomTypeAndRevenue() {
        List<Booking> bookings = List.of(
                new Booking("2026-01-01", "2026-01-03", "Deluxe", "Alice", 3000, 2),
                new Booking("2026-01-05", "2026-01-06", "Standard", "Bob", 1500, 1),
                new Booking("2026-02-01", "2026-02-04", "Deluxe", "Charlie", 3000, 3),
                new Booking("2026-02-10", "2026-02-12", "Suite", "David", 6000, 2),
                new Booking("2026-03-01", "2026-03-02", "Standard", "Eva", 1500, 1),
                new Booking("2026-03-05", "2026-03-06", "Deluxe", "Frank", 3000, 1)
        );

        Map<String, Long> bookingCounts = bookings.stream()
                .collect(Collectors.groupingBy(b -> b.roomType, Collectors.counting()));

        String mostPopularRoomType = bookingCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        Map<String, Double> revenuePerRoomType = bookings.stream()
                .collect(Collectors.groupingBy(
                        b -> b.roomType,
                        Collectors.summingDouble(Booking::revenue)
                ));

        System.out.println("17. Booking counts per room type: " + bookingCounts);
        System.out.println("    Most popular room type: " + mostPopularRoomType);
        System.out.println("    Revenue per room type: " + revenuePerRoomType);
    }
}
