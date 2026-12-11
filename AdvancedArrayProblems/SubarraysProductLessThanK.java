package AdvancedArrayProblems;

import java.util.*;

public class SubarraysProductLessThanK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (k <= 1) {
            System.out.println("Count: 0");
            sc.close();
            return;
        }

        int left = 0;
        long product = 1;
        long count = 0;

        for (int right = 0; right < n; right++) {

            product *= arr[right];

            while (product >= k) {
                product /= arr[left];
                left++;
            }

            count += right - left + 1;
        }

        System.out.println("Count: " + count);

        sc.close();
    }
}