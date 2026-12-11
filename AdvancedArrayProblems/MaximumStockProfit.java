package AdvancedArrayProblems;

import java.util.*;

public class MaximumStockProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        long profit = 0;

        for (int i = 1; i < n; i++) {

            if (prices[i] > prices[i - 1]) {
                profit += (long) prices[i] - prices[i - 1];
            }
        }

        System.out.println("Maximum Profit: " + profit);

        sc.close();
    }
}