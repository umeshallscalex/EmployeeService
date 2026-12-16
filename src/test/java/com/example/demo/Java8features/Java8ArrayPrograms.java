package com.example.demo.Java8features;

import java.util.Arrays;
import java.util.List;

public class Java8ArrayPrograms {
    public static void main(String[] args) {
        int[] numbers = {10, 6, 8, 1};
        //sorting an array in ascending order
        int temp = numbers[0];//
        int len = numbers.length;//3
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                if (numbers[i] > numbers[j]) {
                    temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }

        //sorting an array in descending order
        int[] arr = {10, 6, 8, 1};
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                if (arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (int j = 0; j < arr.length; j++) {
            System.out.println(arr[j]);
        }
        int[] arr1= {10, 6, 8, 1};
        List<Integer > list= Arrays.stream(arr1).boxed().toList();

        List<Integer > newlist= list.stream().sorted().toList();

        System.out.println("Sorted List: " + newlist);

        List<Integer > newlistdesc= list.stream().sorted((a,b)->b.compareTo(a)).toList();

        System.out.println("newlistdesc List: " + newlistdesc);

        int secondlargenum=list.stream().sorted((a,b)->b.compareTo(a)).skip(1).findFirst().orElseThrow();
        System.out.println("secondlargenum List: " + secondlargenum);

    }
}
