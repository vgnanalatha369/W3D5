package IntermediateArrayLogic;

import java.util.*;

public class MaximumNonAdjacentSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long prev2 = 0;
        long prev1 = 0;

        for (int i = 0; i < n; i++) {

            long take = prev2 + arr[i];
            long notTake = prev1;

            long current = Math.max(take, notTake);

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("Maximum Sum: " + prev1);

        sc.close();
    }
}