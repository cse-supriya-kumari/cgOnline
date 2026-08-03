package com.streamapi;

public class Main {
    public static void main(String[] args) {

        System.out.println("ADVANCED MAPPING==========");
        AdvancedMapping.q1_employeesAboveAverageSalary();
        AdvancedMapping.q2_longestStringLength();
        AdvancedMapping.q3_stringToLengthMap();
        AdvancedMapping.q4_productToPriceMap();
        AdvancedMapping.q5_uniqueDepartments();

        System.out.println("\nFLATMAP OPERATIONS");
        FlatMapOperations.q6_flattenListOfLists();
        FlatMapOperations.q7_flattenArraysOfStrings();
        FlatMapOperations.q8_uniqueWordsFromSentences();
        FlatMapOperations.q9_allItemNamesFromOrders();
        FlatMapOperations.q10_flattenMapOfLists();

        System.out.println("\n SORTING COMPLEX");
        SortingComplex.q11_sortStringsByLengthThenAlpha();
        SortingComplex.q12_sortNumbersByAbsoluteValue();

        System.out.println("\nREAL-WORLD SCENARIOS");
        RealWorldScenarios.q13_shoppingCartTotalPerCustomer();
        RealWorldScenarios.q14_libraryMostPublishedGenreAndTopAuthor();
        RealWorldScenarios.q15_deptWiseAvgSalaryLast5Years();
        RealWorldScenarios.q16_studentPercentageAndRank();
        RealWorldScenarios.q17_hotelMostPopularRoomTypeAndRevenue();

        System.out.println("\nCOMPLEX DATA STRUCTURES");
        ComplexDataStructures.q18_flattenMapOfListIntegers();
        ComplexDataStructures.q19_flattenNestedMap();
        ComplexDataStructures.q20_groupByDeptThenSalaryRange();
        ComplexDataStructures.q21_flattenTreeCategories();
        ComplexDataStructures.q22_csvToObjectsAndAnalyze();
    }
}
