package com.paritech.oops;

class Person{
	
	int pid=101;
	String pname="Nagesh";
	
	static int count=5;
	
	void display() {
		int age=35;
		System.out.println("Id :"+pid+"  Name :"+pname+" Age :"+age);
	}
	
	void show() {
		System.out.println("Name :"+pname);
	}
}
public class OOPsExample {

	public static void main(String[] args) {
		
		int id=70;
		
		Person p1=new Person();
		Person p2=new Person();
		Person p3=new Person();
		
//		System.out.println(id);
//		System.out.println(p1.pid);
//		System.out.println(p2.pid);
//		System.out.println(p3.pid);
//		System.out.println(p1.pname);
		System.out.println(p1.count);
		Person.count=45;
		System.out.println(p2.count);
		System.out.println(p3.count);
		p1.display();

	}

}












