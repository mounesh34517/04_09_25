package com.paritech.oops.inheritance;

class Product{
	
	int id;
	String name;
	double price;
	
	void displayProduct() {
		System.out.println("Id :"+id+" Name: "+name+" Price: "+price);
	}
}

class Electronics extends Product{
	
	String brand;
	String model;
	void displayEloctronics() {
		System.out.println("Brand :"+brand+" Model :"+model);
	}
}

class Clothing extends Product{
	
	String size;
	String color;
	
	void displayClothing() {
		System.out.println("Size :"+size+" Color :"+color);
	}
}

class Grocery extends Product{
	
	int weight;
	int quantity;
	
	void dispalyGrocery() {
		System.out.println("Weight :"+weight+" Quantity :"+quantity);
	}
}
public class Ecommerce {

	public static void main(String[] args) {
		
		Electronics e=new Electronics();
		e.id=101;
		e.name="Mobile";
		e.price=20000.00;
		
		e.brand="Samsung";
		e.model="S20";
		
		e.displayProduct();
		e.displayEloctronics();
		
		Clothing c=new Clothing();
		c.id=202;
		c.name="T Shirt";
		c.price=2000.00;
		c.size="L";
		c.color="Pink";
		
		c.displayProduct();
		c.displayClothing();
		
		Grocery g=new Grocery();
		g.id=303;
		g.name="Rice Bag";
		g.price=3000.00;
		g.weight=30;
		g.quantity=2;
		g.displayProduct();
		g.dispalyGrocery();

	}

}
