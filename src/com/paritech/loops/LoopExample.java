package com.paritech.loops;

import java.util.Scanner;

public class LoopExample {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int correctPin=1234;
		boolean success=false;
		
		for(int attempt=1;attempt<=5;attempt++) {
			
			System.out.println("Enter Pin:");
			int pin=sc.nextInt();
			if(pin == correctPin) {
				
				System.out.println("Access is granted...");
				success=true;
				break;
			}
			else {
				System.out.println("Wrong PIN. Attempts Left :"+(5-attempt));
			}
		}
		if(!success) {
			System.out.println("Card Blocked.. Contack Bank...");
		}

	}

}
