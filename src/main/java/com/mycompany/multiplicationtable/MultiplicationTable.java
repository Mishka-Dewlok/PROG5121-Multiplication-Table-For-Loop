/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.multiplicationtable;

/**
 *
 * @author mdewlok
 */
import java.util.Scanner;
public class MultiplicationTable {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for number
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        System.out.println("\nMultiplication Table for " + number + ":\n");

        // For loop from 1 to 10
        for (int i = 1; i <= 10; i++) {
            int result = number * i;

            // Display formatted output
            System.out.println(number + " x " + i + " = " + result);
        }

        input.close();
    }
}
