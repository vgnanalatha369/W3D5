package AdvancedArrayProblems;

import java.util.*;

public class KthLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid K");
            sc.close();
            return;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {

            pq.offer(arr[i]);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        System.out.println("Kth Largest Element: " + pq.peek());

        sc.close();
    }
}