package com.codegnan.arrays;

import java.util.Scanner;

public class Multiplicationofmatrix {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        // Input dimensions of the first matrix
        System.out.print("Enter number of rows of first matrix: ");
        int r1 = scanner.nextInt();
        System.out.print("Enter number of columns of first matrix: ");
        int c1 = scanner.nextInt();
        // Input dimensions of the second matrix
        System.out.print("Enter number of rows of second matrix: ");
        int r2 = scanner.nextInt();
        System.out.print("Enter number of columns of second matrix: ");
        int c2 = scanner.nextInt();
        // Check if matrix multiplication is possible
        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible!");
            System.out.println("Number of columns of first matrix must equal number of rows of second matrix.");
            return;
        }

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] result = new int[r1][c2];
        System.out.println("\nEnter elements of first matrix:"); // Input elements of first matrix
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = scanner.nextInt();
            }
        }
        System.out.println("\nEnter elements of second matrix:"); // Input elements of second matrix
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = scanner.nextInt();
            }
        }
        for (int i = 0; i < r1; i++) { // Multiply matrices
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        System.out.println("\nFirst Matrix:");// Display first matrix
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nSecond Matrix:");// Display second matrix
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(B[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nProduct of the two matrices:");// Display result matrix
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
	}

}
