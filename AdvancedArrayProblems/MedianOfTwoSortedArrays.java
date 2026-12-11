package AdvancedArrayProblems;

import java.util.*;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr1 = new int[n];

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] arr2 = new int[m];

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        if (n > m) {
            int[] temp = arr1;
            arr1 = arr2;
            arr2 = temp;

            int t = n;
            n = m;
            m = t;
        }

        if (n + m == 0) {
            System.out.println("Both arrays are empty");
            sc.close();
            return;
        }

        int left = 0;
        int right = n;

        while (left <= right) {

            int partition1 = (left + right) / 2;
            int partition2 = (n + m + 1) / 2 - partition1;

            int maxLeft1 = partition1 == 0
                ? Integer.MIN_VALUE : arr1[partition1 - 1];

            int minRight1 = partition1 == n
                ? Integer.MAX_VALUE : arr1[partition1];

            int maxLeft2 = partition2 == 0
                ? Integer.MIN_VALUE : arr2[partition2 - 1];

            int minRight2 = partition2 == m
                ? Integer.MAX_VALUE : arr2[partition2];

            if (maxLeft1 <= minRight2 &&
                maxLeft2 <= minRight1) {

                if ((n + m) % 2 == 0) {
                    double median = (
                        (long) Math.max(maxLeft1, maxLeft2)
                        + Math.min(minRight1, minRight2)
                    ) / 2.0;

                    System.out.println("Median: " + median);
                } else {
                    System.out.println(
                        "Median: " +
                        Math.max(maxLeft1, maxLeft2)
                    );
                }

                break;

            } else if (maxLeft1 > minRight2) {
                right = partition1 - 1;
            } else {
                left = partition1 + 1;
            }
        }

        sc.close();
    }
}