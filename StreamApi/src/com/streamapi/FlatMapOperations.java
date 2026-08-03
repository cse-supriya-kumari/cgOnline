package com.streamapi;

import com.streamapi.models.Item;
import com.streamapi.models.Order;

import java.util.*;
import java.util.stream.Collectors;

public class FlatMapOperations {

    // 6.Flatten a list of lists of integers
    public static void q6_flattenListOfLists() {
        List<List<Integer>> listOfLists = List.of(
                List.of(1, 2, 3),
                List.of(4, 5),
                List.of(6, 7, 8, 9)
        );

        List<Integer> flatList = listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println("6. Flattened list: " + flatList);
    }

    // 7.Flatten a list of arrays of strings
    public static void q7_flattenArraysOfStrings() {
        List<String[]> listOfArrays = List.of(
                new String[]{"a", "b"},
                new String[]{"c", "d", "e"},
                new String[]{"f"}
        );

        List<String> flatList = listOfArrays.stream()
                .flatMap(Arrays::stream)
                .collect(Collectors.toList());

        System.out.println("7. Flattened array list: " + flatList);
    }

    // 8.Split sentences into individual words and collect all unique words
    public static void q8_uniqueWordsFromSentences() {
        List<String> sentences = List.of(
                "the quick brown fox",
                "the fox jumps over",
                "the lazy dog sleeps"
        );

        Set<String> uniqueWords = sentences.stream()
                .flatMap(s -> Arrays.stream(s.split("\\s+")))
                .collect(Collectors.toCollection(TreeSet::new)); // sorted unique set

        System.out.println("8. Unique words: " + uniqueWords);
    }

    // 9.Given a list of orders (each with list of items), get all item names
    public static void q9_allItemNamesFromOrders() {
        List<Order> orders = List.of(
                new Order("Alice", List.of(new Item("Pen", 10), new Item("Book", 100))),
                new Order("Bob", List.of(new Item("Bag", 500), new Item("Pen", 10)))
        );

        List<String> allItemNames = orders.stream()
                .flatMap(o -> o.items.stream())
                .map(i -> i.name)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("9. All item names: " + allItemNames);
    }

    // 10.Flatten a map of lists into a single list
    public static void q10_flattenMapOfLists() {
        Map<String, List<Integer>> map = new LinkedHashMap<>();
        map.put("a", List.of(1, 2, 3));
        map.put("b", List.of(4, 5));
        map.put("c", List.of(6));

        List<Integer> flatList = map.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        System.out.println("10. Flattened map values: " + flatList);
    }
}
