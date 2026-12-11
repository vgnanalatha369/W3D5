package AdvancedArrayProblems;

import java.util.*;

public class MinimumLengthSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int left = 0;
        long sum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            while (sum >= k) {

                minLength = Math.min(
                    minLength, right - left + 1
                );

                sum -= arr[left];
                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No valid subarray found");
        } else {
            System.out.println("Minimum Length: " + minLength);
        }

        sc.close();
    }
}