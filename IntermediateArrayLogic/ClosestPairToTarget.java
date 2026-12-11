package IntermediateArrayLogic;

import java.util.*;

public class ClosestPairToTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (n < 2) {
            System.out.println("At least two elements required");
            sc.close();
            return;
        }

        Arrays.sort(arr);

        int left = 0;
        int right = n - 1;

        long minDifference = Long.MAX_VALUE;
        int first = 0;
        int second = 0;

        while (left < right) {

            long sum = (long) arr[left] + arr[right];
            long difference = Math.abs(sum - k);

            if (difference < minDifference) {
                minDifference = difference;
                first = arr[left];
                second = arr[right];
            }

            if (sum < k) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Closest Pair: " + first + " + " + second);
        System.out.println("Sum: " + ((long) first + second));

        sc.close();
    }
}