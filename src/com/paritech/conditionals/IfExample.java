package com.paritech.conditionals;

import java.util.Scanner;

public class IfExample {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Hotel Menu");
		System.out.println("1. Dosa");
		System.out.println("2. Idly");
		System.out.println("3. Upma");
		System.out.println("4. Puri");
		System.out.println("5. Chapati");
		System.out.println("6. Exit");
		
		
		System.out.println("Enter your choice:");
		int num=sc.nextInt();
		
		switch(num) {
		
		case 1:
			System.out.println("You selected Dosa and Price is 50.");
			break;
		case 2:
			System.out.println("You selected Idly and Price is 30.");
			break;
		case 3:
			System.out.println("You selected Upma and Price is 40.");
			break;
		case  4:
			System.out.println("You selected Puri and Price is 60.");
			break;
		case 5:
			System.out.println("You selected Chapati and Price is 20.");
			break;
		case 6:
			System.out.println("You selected to Exit Thank you...");
			break;
		default:
			System.out.println("Kindly Choose correct option...");
		}
		
		
		
		
		
		
		
		
		
		
		
//		if(num>0 && num<110) {
//			
//			System.out.println(num+" is Accepted");
//		}
//		else {
//			System.out.println(num+" is not Accepted");
//		}
//		
		
//		if(num>=0) {
//			
//		}
//		else {
//			System.out.println("kindly enter Positive Number to check..");
//		}
//		
		
		
		

	}

}



















