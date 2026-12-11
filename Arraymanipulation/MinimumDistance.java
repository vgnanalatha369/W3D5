package Arraymanipulation;

import java.util.*;

public class MinimumDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        int lastX = -1;
        int lastY = -1;
        int min = Integer.MAX_VALUE;

        if (x == y) {
            int previous = -1;

            for (int i = 0; i < n; i++) {
                if (arr[i] == x) {
                    if (previous != -1) {
                        min = Math.min(min, i - previous);
                    }
                    previous = i;
                }
            }
        } else {
            for (int i = 0; i < n; i++) {

                if (arr[i] == x) {
                    lastX = i;
                }

                if (arr[i] == y) {
                    lastY = i;
                }

                if (lastX != -1 && lastY != -1) {
                    min = Math.min(min, Math.abs(lastX - lastY));
                }
            }
        }

        if (min == Integer.MAX_VALUE) {
            System.out.println("Elements not found");
        } else {
            System.out.println("Minimum Distance: " + min);
        }

        sc.close();
    }
}