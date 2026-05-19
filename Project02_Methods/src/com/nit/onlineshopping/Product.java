package com.nit.onlineshopping;

import java.util.Arrays;
import java.util.List;

public class Product {
	
	int productId;
	String productName;
	double productPrice;
	int productQuantity;
	
	public Product(int productId,String productName,double productPrice,int prodcutQuantity) {
		this.productId=productId;
		this.productName=productName;
		this.productPrice=productPrice;
		this.productQuantity=prodcutQuantity;
	}
	
	public double calculateTotalPrice() {
		double totalPrice=productPrice*productQuantity;
		
		return totalPrice;
	}

	public   void displayProductDetails() {
		System.out.println("============Product Information============");
		System.out.println("Product Id\t:"+productId);
		System.out.println("Product Name\t:"+productName);
		System.out.println("Product Price\t:"+productPrice);
		System.out.println("Product Quantity:"+productQuantity);
		
	}
	
	public int getProductId() {
		return productId;
	}


	
	

	
	
	

}
