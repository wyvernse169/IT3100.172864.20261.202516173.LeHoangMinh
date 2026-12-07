package hust.soict.computerscience.lab02;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter height n: ");
        int n = keyboard.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        keyboard.close();
    }
}