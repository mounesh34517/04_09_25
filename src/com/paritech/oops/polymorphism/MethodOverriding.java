package com.paritech.oops.polymorphism;

import java.util.ArrayList;

class Payment{
	
	void pay(int amount) {
		System.out.println("Paying amount in General mode:"+amount);
	}
}
class CreditCard extends Payment{
	@Override
	void pay(int amount) {
		System.out.println("Paying amount with Credit Card:"+amount);
	}
}

class DebitCard extends Payment{
	@Override
	void pay(int amount) {
		System.out.println("Paying amount with Debit Card:"+amount);
	}
}
class NetBanking extends Payment{
	@Override
	void pay(int amount) {
		System.out.println("Paying amount with Net Banking:"+amount);
	}
}
public class MethodOverriding {

	public static void main(String[] args) {
		
		Payment p;
		
		p=new CreditCard();
		
		p.pay(1000);
		
		p=new DebitCard();
		p.pay(1500);

		p=new NetBanking();
		p.pay(500);
		
		
		
	}

}
