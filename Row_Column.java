package com.codegnan.arrays;

import java.util.Scanner;

public class Row_Column {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of rows: ");// Input number of rows and columns
	        int rows = sc.nextInt();
	        System.out.print("Enter number of columns: ");
	        int cols = sc.nextInt();
	        int[][] arr = new int[rows][cols];
	        System.out.println("Enter the elements of the array:");// Input elements into the array
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                arr[i][j] = sc.nextInt();
	            }
	        }
	        System.out.println("\nThe 2D array is:");// Display the array
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                System.out.print(arr[i][j] + " ");
	            }
	            System.out.println();
	        }
	        System.out.println("\nRow-wise Product:");// Calculate row-wise product
	        for (int i = 0; i < rows; i++) {
	            int rowProduct = 1;
	            for (int j = 0; j < cols; j++) {
	                rowProduct *= arr[i][j];
	            }
	            System.out.println("Product of row " + (i + 1) + " = " + rowProduct);
	        }

	        System.out.println("\nColumn-wise Product:");// Calculate column-wise product
	        for (int j = 0; j < cols; j++) {
	            int colProduct = 1;
	            for (int i = 0; i < rows; i++) {
	                colProduct *= arr[i][j];
	            }
	            System.out.println("Product of column " + (j + 1) + " = " + colProduct);
	        }

			sc.close();
	}

}
