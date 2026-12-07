package hust.soict.computerscience.lab02;

import java.util.Scanner;

public class MaxMinDiscount{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select mode:");
        System.out.println("1. Use default constant array");
        System.out.println("2. Input media items from keyboard");
        System.out.print("Your choice (1/2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        String[] title;
        double[] cost;

        if (choice == 2) {
            System.out.print("Enter number of media items: ");
            int n = scanner.nextInt();
            scanner.nextLine();

            title = new String[n];
            cost = new double[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Enter title for item " + (i + 1) + ": ");
                title[i] = scanner.nextLine();
                System.out.print("Enter cost for item " + (i + 1) + ": ");
                cost[i] = scanner.nextDouble();
                scanner.nextLine();
            }
        } else {
            title = new String[]{"Lion King", "Star Wars", "Aladin", "Frozen", "Coco"};
            cost = new double[]{19.95, 24.95, 18.99, 27.50, 15.00};
            System.out.println("\nUsing default constant array.");
        }

        int maxIdx = 0;
        int minIdx = 0;
        double total = 0;

        for (int i = 0; i < cost.length; i++) {
            if (cost[i] > cost[maxIdx]) maxIdx = i;
            if (cost[i] < cost[minIdx]) minIdx = i;

            double finalCost = cost[i] > 20 ? cost[i] * 0.9 : cost[i];
            total += finalCost;
        }

        System.out.println("\n--- RESULT ---");
        System.out.println("Max: " + title[maxIdx] + " - $" + cost[maxIdx]);
        System.out.println("Min: " + title[minIdx] + " - $" + cost[minIdx]);
        System.out.printf("Total after discount: $%.2f\n", total);

        scanner.close();
    }
}