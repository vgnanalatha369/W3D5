package IntermediateArrayLogic;

import java.util.*;

public class MinimumJumps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n <= 1) {
            System.out.println("Minimum Jumps: 0");
            sc.close();
            return;
        }

        if (arr[0] == 0) {
            System.out.println("Last index cannot be reached");
            sc.close();
            return;
        }

        long maxReach = arr[0];
        long steps = arr[0];
        int jumps = 1;

        for (int i = 1; i < n - 1; i++) {

            maxReach = Math.max(maxReach, (long) i + arr[i]);

            steps--;

            if (steps == 0) {
                jumps++;

                if (i >= maxReach) {
                    System.out.println("Last index cannot be reached");
                    sc.close();
                    return;
                }

                steps = maxReach - i;
            }
        }

        System.out.println("Minimum Jumps: " + jumps);

        sc.close();
    }
}