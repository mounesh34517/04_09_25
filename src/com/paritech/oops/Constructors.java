package com.paritech.oops;

class Person1{
	
	int age;
	String name;
	String address;
	
	Person1(int ag,String n,String ad){
		age=ag;
		name=n;
		address=ad;
	}
	Person1(String n,String ad,int ag){
		age=ag;
		name=n;
		address=ad;
	}
	Person1(Person1 p){
		age=p.age;
		name=p.name;
		address=p.address;
		
	}
	
	int add() {
		
		int z=10+20;
		return z;
	}
	
	
}


public class Constructors {

	public static void main(String[] args) {
	
		Person1 p1=new Person1(25,"Jahnavi","Bangalore");
		Person1 p2=new Person1(23,"Ankith","Madhya Pradesh");
		Person1 p3=new Person1("Naveen","Madanapalli",21);
		Person1 p4=new Person1(p2);
		System.out.println(p1.add());
		System.out.println(p1.age+"  "+p1.name+" "+p1.address);
		System.out.println(p2.age+"  "+p2.name+" "+p2.address);
		System.out.println(p3.age+"  "+p3.name+" "+p3.address);
		System.out.println(p4.age+"  "+p4.name+" "+p4.address);
	}

}






















