package com.paritech.strings;

import java.util.Scanner;
public class StringExample {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine(); // Reads the full line for the name

        System.out.print("Enter your age: ");
        int age = sc.nextInt(); // Reads only the number
        sc.nextLine(); // <-- This is the fix! It consumes the leftover 'Enter' key press.

        System.out.print("Enter your gender: ");
        String gender = sc.nextLine(); // This now correctly waits for you to type
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.println("Enter Your Name:");
//		String name=sc.nextLine().trim();
//		
//		System.out.println("Enter your email id:");
//		String email=sc.nextLine().trim();
//
//		StringBuffer errors=new StringBuffer();
//		
//		if(name.isEmpty()) {
//			errors.append("Name is invalid..");
//		}
//	
//		if(!email.contains("@gmail.com") || (!email.contains("."))) {
//			errors.append("Email id is invalid..");
//		}
//		
//		if(errors.length()>0) {
//			System.out.println(errors);
//		}
//		else {
//			System.out.println("Validation is successful...");
//		}
//		
//		
		
		
		
		
//		StringBuffer sb1=new StringBuffer("Nagesh");
//		
//		System.out.println(sb1);
//		System.out.println(System.identityHashCode(sb1));
//		sb1.append(" Babu");
//		System.out.println(sb1);
//		System.out.println(System.identityHashCode(sb1));
//		sb1.reverse();
//		System.out.println(sb1);
		
		
		
		
		
		
		
		
		
		
		
		
		
//		System.out.println(name1);
//		System.out.println(name1.length());
//		System.out.println(name1.charAt(5));
//		System.out.println(name1.equalsIgnoreCase(name2));
//		System.out.println(name2);
//		System.out.println(name2.concat(name1));
//		System.out.println(name2);
		
		
		
		
		
		
		
		
		
//		name="Harish";
//		System.out.println(name);
//		System.out.println(System.identityHashCode(name));
//		name="Nagesh";
//		System.out.println(name);
//		System.out.println(System.identityHashCode(name));
//		name="Harish";
//		System.out.println(name);
//		System.out.println(System.identityHashCode(name));
	}

}




























