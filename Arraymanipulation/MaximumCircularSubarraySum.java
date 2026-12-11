package Arraymanipulation;

import java.util.*;

public class MaximumCircularSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int total = 0;

        int maxEnding = arr[0];
        int maxSum = arr[0];

        int minEnding = arr[0];
        int minSum = arr[0];

        total = arr[0];

        for (int i = 1; i < n; i++) {

            total += arr[i];

            maxEnding = Math.max(arr[i], maxEnding + arr[i]);
            maxSum = Math.max(maxSum, maxEnding);

            minEnding = Math.min(arr[i], minEnding + arr[i]);
            minSum = Math.min(minSum, minEnding);
        }

        int answer;

        if (maxSum < 0) {
            answer = maxSum;
        } else {
            answer = Math.max(maxSum, total - minSum);
        }

        System.out.println("Maximum Circular Subarray Sum: " + answer);

        sc.close();
    }
}