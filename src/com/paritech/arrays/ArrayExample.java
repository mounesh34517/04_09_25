package com.paritech.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayExample {

	public void show() {
		System.out.println("I am from another package of Arrays..");
	}
	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		int arr1[]= {100,34,24,5,67,8};
		int arr2[]= {100,34,24,5,67,8};

		boolean same=Arrays.equals(arr1, arr2);
		System.out.println(same);
		
		
		
		
		
		
		//		System.out.println("Length:"+arr.length);
//		
//		for(int x: arr) {
//			System.out.print(x+"  ");
//		}
//		System.out.println();
//		
//		Arrays.fill(arr,0,3,111);
//		
//		for(int x: arr) {
//			System.out.print(x+"  ");
//		}
//		System.out.println();
		
		
		
		
//		Arrays.sort(arr);
//		int result= Arrays.binarySearch(arr, 10);
//		System.out.println("Result:"+result);
//		System.out.println();
//		Arrays.sort(arr,2,6);
//		for(int x: arr) {
//			System.out.print(x+"  ");
//		}
//		System.out.println("Enter how many marks you want to store:");
//		int size=sc.nextInt();
//		int marks[]=new int[size];
//		
//		
//	for(int i=0;i<marks.length;i++) {
//		System.out.println("Enter the "+(i+1) +" subject marks:");
//		marks[i]=sc.nextInt();
//	}
//	int totalMarks=0;
//	double aveMarks=0.0;
//	
//	for(int i=0;i<marks.length;i++) {
//		totalMarks+=marks[i];
//	}
//	aveMarks=totalMarks/marks.length;
//	
//		System.out.println("Total Marks:"+totalMarks);
//		System.out.println("Average Marks:"+aveMarks);
//		
//		
//		
//		for(int i=0;i<5;i++) {
//			System.out.println(numbers[i]);
//			
//		}
		
	}

}





















