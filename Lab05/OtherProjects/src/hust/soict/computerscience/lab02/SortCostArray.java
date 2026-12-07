package hust.soict.computerscience.lab02;

import java.util.Arrays;
import java.util.Scanner;

public class SortCostArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select mode:");
        System.out.println("1. Use default constant array");
        System.out.println("2. Input array from keyboard");
        System.out.print("(Enter 1 or 2)");
        int choice = scanner.nextInt();

        double[] myArray;

        if (choice == 2) {
            System.out.print("Enter the size of the array: ");
            int n = scanner.nextInt();
            myArray = new double[n];
            System.out.println("Enter " + n + " numbers:");
            for (int i = 0; i < n; i++) {
                myArray[i] = scanner.nextDouble();
            }
        } else {
            myArray = new double[]{1789, 2035, 1899, 1456, 2013};
            System.out.println("\nUsing default constant array.");
        }

        System.out.println("Original Array: " + Arrays.toString(myArray));

        Arrays.sort(myArray);
        System.out.println("Sorted Array:   " + Arrays.toString(myArray));

        double sum = 0;
        for (double num : myArray) {
            sum += num;
        }
        double average = sum / myArray.length;

        System.out.println("Sum of array elements: " + sum);
        System.out.println("Average value of array elements: " + average);

        scanner.close();
    }
}