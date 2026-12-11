package Arraymanipulation;

import java.util.*;

public class MaximumOccurringElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxFrequency = 0;
        int answer = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            int count = map.getOrDefault(arr[i], 0) + 1;

            map.put(arr[i], count);

            if (count > maxFrequency ||
                (count == maxFrequency && arr[i] < answer)) {

                maxFrequency = count;
                answer = arr[i];
            }
        }

        System.out.println("Maximum Occurring Element: " + answer);
        System.out.println("Frequency: " + maxFrequency);

        sc.close();
    }
}