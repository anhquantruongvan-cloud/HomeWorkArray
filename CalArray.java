package Lec09_ArrayArrayList;

import java.util.Scanner;

/**
 * 20 mua 1 bai hoc
 */
public class CalArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int integer = sc.nextInt();
        int[] array = new int[integer];

        for (int i = 0; i < 5; i++) {
            System.out.println("Element " + i + ":");
            array[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < integer; i++) {
            sum += array[i];
        }
        double average = (double) sum / integer;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}
