package Arraymanipulation;

import java.util.*;

public class MaximumMinimumOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        int index = 0;

        while (left <= right) {

            result[index++] = arr[right--];

            if (left <= right) {
                result[index++] = arr[left++];
            }
        }

        System.out.println(Arrays.toString(result));
        sc.close();
    }
}