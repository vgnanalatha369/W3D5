package AdvancedArrayProblems;

import java.util.*;

public class MaximumSumRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        long maxSum = Long.MIN_VALUE;

        for (int left = 0; left < cols; left++) {

            long[] temp = new long[rows];

            for (int right = left; right < cols; right++) {

                for (int i = 0; i < rows; i++) {
                    temp[i] += arr[i][right];
                }

                long currentSum = temp[0];
                long bestSum = temp[0];

                for (int i = 1; i < rows; i++) {

                    currentSum = Math.max(
                        temp[i], currentSum + temp[i]
                    );

                    bestSum = Math.max(bestSum, currentSum);
                }

                maxSum = Math.max(maxSum, bestSum);
            }
        }

        System.out.println("Maximum Rectangle Sum: " + maxSum);

        sc.close();
    }
}