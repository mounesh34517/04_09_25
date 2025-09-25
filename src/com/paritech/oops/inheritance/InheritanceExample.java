package com.paritech.oops.inheritance;

import com.paritech.arrays.*;

class First{
	int num1=100;
	
	void display1() {
		System.out.println("Display method from First class: Number:"+num1);
	}
}

class Second extends First{
	
	int num2=200;
	
	void display2() {
		System.out.println("Display method from Second class: Numbers:"+num1+" "+num2);
	}
}

class Third extends Second{
	
	int num3=300;
	void display() {
		System.out.println("Display method from Third class: Number:"+(num3));
	}
}
public class InheritanceExample {

	public static void main(String[] args) {
		
//		First f=new First();
//		Second s=new Second();
		Third t=new Third();
		
//		t.display1();
//		t.display2();
		t.display();
//		t.show();
	}

}



















