package com.codegnan.arrays;

import java.util.Scanner;

public class SumofRows {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of rows: ");// Input number of rows and columns
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();
        int[][] arr = new int[rows][cols];
        System.out.println("Enter the elements of the array:");// Input elements into the array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = scanner.nextInt();
            }
        }
        System.out.println("\nThe 2D array is:");// Display the array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nRow-wise sum:");// Calculate and display row-wise sum
        for (int i = 0; i < rows; i++) {
            int rowSum = 0;
            for (int j = 0; j < cols; j++) {
                rowSum += arr[i][j];
            }
            System.out.println("Sum of row " + (i + 1) + " = " + rowSum);
        }

        scanner.close();
	}

}
