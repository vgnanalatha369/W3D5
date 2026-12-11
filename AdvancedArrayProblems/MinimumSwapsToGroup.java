package AdvancedArrayProblems;

import java.util.*;

public class MinimumSwapsToGroup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int good = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] <= k) {
                good++;
            }
        }

        if (good <= 1) {
            System.out.println("Minimum Swaps: 0");
            sc.close();
            return;
        }

        int bad = 0;

        for (int i = 0; i < good; i++) {
            if (arr[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        for (int i = good; i < n; i++) {

            if (arr[i - good] > k) {
                bad--;
            }

            if (arr[i] > k) {
                bad++;
            }

            minSwaps = Math.min(minSwaps, bad);
        }

        System.out.println("Minimum Swaps: " + minSwaps);

        sc.close();
    }
}