package com.example.demo.Java8features;

import java.util.ArrayList;
import java.util.List;

public class DSAPrograms {

    public static void main(String[] args) {

        int[] numbers = {1, 10, 3, 4, 5, 6, 7, 8, 9};

        int target = 5;

        DSAPrograms dsaPrograms = new DSAPrograms();
        int min = dsaPrograms.findMin(numbers);
        System.out.println("Minimum Number: " + min);

        int max = dsaPrograms.findMax(numbers);
        System.out.println("Maximum Number: " + max);

        int[] indexes = dsaPrograms.findIndexesOfSum(numbers, target);
        System.out.println("Indexes of Sum: " + indexes[0] + ", " + indexes[1]);

        int[] numindex=dsaPrograms.findIndexesOfSum(numbers,target)   ;

        System.out.println(" optimum Indexes of Sum: " + indexes[0] + ", " + indexes[1]);

        //SORTING AN ARRAY
        int[] sortedArray = java.util.Arrays.stream(numbers).sorted().toArray();
        System.out.print("Sorted Array: ");
        for (int num : sortedArray) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Sorted List: " + java.util.Arrays.toString(sortedArray));

        //sorting an array in descending order
        int[] sortedArrayDesc = java.util.Arrays.stream(numbers).boxed()
                .sorted((a, b) -> b.compareTo(a))
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.print("Sorted Array Descending: ");
        for (int num : sortedArrayDesc) {
            System.out.print(num + " ");
        }
        System.out.println();


           Parent p =new Child();
           List al = new ArrayList();
            p.myshow();


    }

    //MINIMUM NUMBER IN AN ARRAY
    public int findMin(int[] numbers) {
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    //MAXIMUM NUMBER IN AN ARRAY
    public int findMax(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    //FIND INDEXES OF SUM OF TARGET NUMBER 5

    public int[] findIndexesOfSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    //FIND INDEXES OF SUM OF TARGET NUMBER 5 optimized using HashMap
    public int[] findIndexesOfSumOptimized(int[] numbers, int target) {
        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int complement = target - numbers[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(numbers[i], i);
        }
        return new int[]{-1, -1};
    }
}