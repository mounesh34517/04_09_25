package com.paritech.arrays;

import java.util.Scanner;

public class ArrayExample2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many rows you want:");
		int rows=sc.nextInt();
		System.out.println("Enter how many columns you want:");
		int cols=sc.nextInt();
		
		int[][] matrix=new int[rows][cols];
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.println("Enter row "+(i+1)+"-->"+(j+1)+" value:");
				matrix[i][j]=sc.nextInt();
			}
		}
		System.out.println("Your Final matrix data:");
		
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.print(matrix[i][j]+"  ");				
			}
			System.out.println();
		}
	}

}
