package com.codegnan.arrays;

import java.util.Scanner;

public class SumofColumn {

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
        System.out.println("\nColumn-wise sum:");// Calculate and display column-wise sum
        for (int j = 0; j < cols; j++) {
            int colSum = 0;
            for (int i = 0; i < rows; i++) {
                colSum += arr[i][j];
            }
            System.out.println("Sum of column " + (j + 1) + " = " + colSum);
        }

        scanner.close();
	}

}
