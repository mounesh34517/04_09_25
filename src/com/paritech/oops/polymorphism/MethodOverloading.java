package com.paritech.oops.polymorphism;

class Cart{
	
	void addItem(int pId) {
		System.out.println("Product is added to Cart with Id:"+pId);
	}
	void addItem(int pId,int quantity) {
		System.out.println("Product added to Cart with Id:"+pId+" quantity of :"+quantity);
	}
	void addItem(int pId, String coupon) {
		System.out.println("Product added to Cart with Id:"+pId+" along with Coupon:"+coupon);
	}
	void addItem(String brand,int pId) {
		System.out.println("Product added to Cart with Id:"+pId+" along with Brand:"+brand);
	}
	
}




public class MethodOverloading {

	public static void main(String[] args) {
		
		Cart cart=new Cart();
		cart.addItem(101);
		cart.addItem(201, 2);
		cart.addItem(333, 5);
		cart.addItem("Amazon",777);
		cart.addItem(105, "NEWUSER50");

	}

}
