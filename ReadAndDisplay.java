package Lec09_ArrayArrayList;

import java.util.Scanner;

/**
 * 20 mua 1 bai hoc
 */
public class ReadAndDisplay {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            a[i] = sc.nextInt();
        }
        
        System.out.print("Array: [");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]);

            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
