package IntermediateArrayLogic;

import java.util.*;

public class MaximumDistanceSameElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        int maxDistance = 0;

        for (int i = 0; i < n; i++) {

            if (map.containsKey(arr[i])) {

                int distance = i - map.get(arr[i]);

                maxDistance = Math.max(maxDistance, distance);

            } else {
                map.put(arr[i], i);
            }
        }

        System.out.println("Maximum Distance: " + maxDistance);

        sc.close();
    }
}