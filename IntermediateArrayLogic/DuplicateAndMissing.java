package IntermediateArrayLogic;

import java.util.*;

public class DuplicateAndMissing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int i = 0;

        while (i < n) {

            int correctIndex = arr[i] - 1;

            if (arr[i] != arr[correctIndex]) {
                int temp = arr[i];
                arr[i] = arr[correctIndex];
                arr[correctIndex] = temp;
            } else {
                i++;
            }
        }

        int duplicate = -1;
        int missing = -1;

        for (i = 0; i < n; i++) {

            if (arr[i] != i + 1) {
                duplicate = arr[i];
                missing = i + 1;
                break;
            }
        }

        System.out.println("Duplicate: " + duplicate);
        System.out.println("Missing: " + missing);

        sc.close();
    }
}