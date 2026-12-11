package Arraymanipulation;

import java.util.*;

public class SmallestMissingPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            while (arr[i] >= 1 && arr[i] <= n &&
                   arr[arr[i] - 1] != arr[i]) {

                int temp = arr[i];
                arr[i] = arr[temp - 1];
                arr[temp - 1] = temp;
            }
        }

        int answer = n + 1;

        for (int i = 0; i < n; i++) {
            if (arr[i] != i + 1) {
                answer = i + 1;
                break;
            }
        }

        System.out.println(answer);
        sc.close();
    }
}