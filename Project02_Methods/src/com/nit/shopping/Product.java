package com.nit.shopping;

public class Product {
	
	String productName="Samsung Zfold";
	double poductPrice=150000;
	int quantity=2;

	public double calculateTotalPrice() {
		return  poductPrice*quantity;
	}
	public static void main(String[] args) {
		
		Product product1 =new Product();
	System.out.println("Total Price of Product\t:"+product1.calculateTotalPrice());
		

	}

}
