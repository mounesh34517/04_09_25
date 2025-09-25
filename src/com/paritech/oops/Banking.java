package com.paritech.oops;

import java.util.Scanner;

class Account{
	
	int balance;
	
	void deposit(int amount) {
		balance+=amount;
		System.out.println(amount+" is Deposited. and Current Balance:"+balance);
	}
	void withdraw(int amount) {
		if(balance>=amount) {
			balance-=amount;
			System.out.println(amount+" is withdrawn. and Current Balance:"+balance);
		}
		else {
			System.out.println("Insufficient Funds, Can't withdraw.");
		}
		
	}
	void checkBalance() {
		System.out.println("Your current account balance is:"+balance);
	}
}


public class Banking {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		Account ac=new Account();
		while(true) {
			System.out.println("---Banking Services---");
			System.out.println("----------------------");
			System.out.println("1. Account Services.");
			System.out.println("2. Helpline Numbers.");
			System.out.println("3. Exit.");
			System.out.println("Choose Your option:");
			int option=sc.nextInt();
			
			switch(option) {
			case 1:
				System.out.println("---Account Services---");
				System.out.println("----------------------");
				System.out.println("1. Check Balance.");
				System.out.println("2. Deposit.");
				System.out.println("3. Withdraw.");
				System.out.println("Choose Your option:");
				int choice=sc.nextInt();
				switch(choice) {
				case 1:
					ac.checkBalance();
					break;
				case 2:
					System.out.println("Enter amount to deposit:");
					int amount=sc.nextInt();
					ac.deposit(amount);
					break;
				case 3:
					System.out.println("Enter amount to withdraw:");
					amount=sc.nextInt();
					ac.withdraw(amount);
					break;
				default:
					System.out.println("Choose Options correctly..");
				}
			break;
			case 2:
				System.out.println("Helpline Numbers: 1800 999 777");
				break;
			case 3: 
				System.exit(0);
				break;
			default:
				System.out.println("Choose Correct Option...");	
			}
//			sc.close();
		}
	
	}

}















