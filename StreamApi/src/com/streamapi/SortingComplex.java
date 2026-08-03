package com.streamapi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingComplex {

    // 11. Sort strings by length, then alphabetically
    public static void q11_sortStringsByLengthThenAlpha() {
        List<String> strings = new ArrayList<>(List.of("banana", "kiwi", "fig", "apple", "date", "pear"));

        List<String> sorted = strings.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());

        System.out.println("11. Sorted by length then alphabetically: " + sorted);
    }

    // 12. Sort numbers by their absolute value
    public static void q12_sortNumbersByAbsoluteValue() {
        List<Integer> numbers = new ArrayList<>(List.of(-5, 3, -1, 8, -9, 2));

        List<Integer> sorted = numbers.stream()
                .sorted(Comparator.comparingInt(Math::abs))
                .collect(Collectors.toList());

        System.out.println("12. Sorted by absolute value: " + sorted);
    }
}
