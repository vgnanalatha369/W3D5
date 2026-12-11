package IntermediateArrayLogic;

import java.util.*;

public class MaximumSumCircularRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Array is empty");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        long sum = 0;
        long currentValue = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            sum += arr[i];
            currentValue += (long) i * arr[i];
        }

        long maxValue = currentValue;

        for (int i = n - 1; i > 0; i--) {

            currentValue = currentValue + sum - (long) n * arr[i];

            maxValue = Math.max(maxValue, currentValue);
        }

        System.out.println("Maximum Rotation Sum: " + maxValue);

        sc.close();
    }
}