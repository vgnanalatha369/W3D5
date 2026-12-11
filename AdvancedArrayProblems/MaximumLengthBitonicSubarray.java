package AdvancedArrayProblems;

import java.util.*;

public class MaximumLengthBitonicSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("Maximum Length: 0");
            sc.close();
            return;
        }

        int[] inc = new int[n];
        int[] dec = new int[n];

        Arrays.fill(inc, 1);
        Arrays.fill(dec, 1);

        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                inc[i] = inc[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > arr[i + 1]) {
                dec[i] = dec[i + 1] + 1;
            }
        }

        int maxLength = 1;

        for (int i = 0; i < n; i++) {
            int length = inc[i] + dec[i] - 1;

            maxLength = Math.max(maxLength, length);
        }

        System.out.println("Maximum Bitonic Length: " + maxLength);

        sc.close();
    }
}