package org.onlywar.katas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Snail {

    public static int[] snail(int[][] array) {

        int i = 0;
        int j = 0;

        int deltaI = 0;
        int deltaJ = 1;

        int limitI = 0;
        int limitJ = 0;

        List<Integer> result = new ArrayList<>();
        System.out.println(array.length);

        int count = Arrays.stream(array).map(row -> row.length).reduce(0, Integer::sum);

        while(result.size() < count) {
            result.add(array[i][j]);

            if (j == array[i].length - limitJ - 1 && i == limitI) {
                deltaJ = 0;
                deltaI = 1;
            }

            else if (i == array.length - limitI - 1 && j == array[i].length - limitJ - 1) {
                deltaJ = -1;
                deltaI = 0;
            }

            else if (i == limitI && j == limitJ && deltaI < 0) {
                deltaJ = 1;
                deltaI = 0;
                limitJ++;
            }

            else if (j == limitJ && i == array.length - 1 - limitI && deltaJ < 0) {
                deltaJ = 0;
                deltaI = -1;
                limitI++;
            }

            i += deltaI;
            j += deltaJ;
        }

        return result.stream().mapToInt(n -> n).toArray();
    }

    public static void play() {
        int[][] array
                = {{1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}};

        System.out.println("Snail: " + Arrays.toString(snail(array)));
    }
}
