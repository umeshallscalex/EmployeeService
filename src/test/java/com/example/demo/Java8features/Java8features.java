package com.example.demo.Java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Java8features {

    public static void main(String[] args) {
        int[] numbers = {1, 8, 3, 4, 5};

        //convert int[] to List<Integer> using Java 8 streams
        List<Integer> list = Arrays.stream(numbers).boxed().toList();
        System.out.println("List: " + list);

        //Finding the maximum value in the list using Java 8 streams
        int max = list.stream().max(Integer::compare).orElseThrow();
        System.out.println("Max: " + max);

        //Finding the minimum value in the list using Java 8 streams
        int min = list.stream().min(Integer::compare).orElseThrow();
        System.out.println("Min: " + min);

        //Calculating the sum of all elements in the list using Java 8 streams
        int sum = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Sum: " + sum);

        // Calculating the average of all elements in the list using Java 8 streams
        double average = list.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println("Average: " + average);

        // Filtering even numbers from the list using Java 8 streams
        List<Integer> evenNumbers = list.stream().filter(n -> n % 2 == 0).toList();
        System.out.println("Even Numbers: " + evenNumbers);

        // Filtering odd numbers from the list using Java 8 streams
        List<Integer> oddNumbers = list.stream().filter(n -> n % 2 != 0).toList();
        System.out.println("Odd Numbers: " + oddNumbers);

        // Sorting the list in ascending order using Java 8 streams
        List<Integer> sortedList = list.stream().sorted().toList();
        System.out.println("Sorted List: " + sortedList);

        List al=new ArrayList();

        // Sorting the list in descending order using Java 8 streams
        List<Integer> sortedListDesc = list.stream().sorted((a, b) -> b.compareTo(a)).toList();
        System.out.println("Sorted List Descending: " + sortedListDesc);

        // Removing duplicates from the list using Java 8 streams
        List<Integer> distinctList = list.stream().distinct().toList();
        System.out.println("Distinct List: " + distinctList);

        //finding 2nd largest number in the list using Java 8 streams
        int secondLargest = list.stream().sorted((a, b) -> b.compareTo(a)).distinct().skip(1).findFirst().orElseThrow();
        System.out.println("Second Largest: " + secondLargest);
    }
}
