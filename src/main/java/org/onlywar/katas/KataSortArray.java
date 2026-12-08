package org.onlywar.katas;

/*
You will be given an array of numbers. You have to sort the odd numbers in ascending order while leaving the even
numbers at their original positions.
 */

import java.util.Arrays;
import java.util.stream.IntStream;

public abstract class KataSortArray {

    public static int[] sortArray(int[] array) {

        int[] sorted = IntStream.of(array).filter(i -> i % 2 == 1).sorted().toArray();
        
        for (int i = 0, j = 0; i < array.length; i++) {
            if (array[i] % 2 == 1) {
                array[i] = sorted[j];
                j++;
            }
        }
        
        return array;
    }

    public static void play(){
        System.out.println("KataSortArray: " + Arrays.stream(sortArray(new int[]{5, 8, 6, 3, 4})).boxed().toList());
    }

}
