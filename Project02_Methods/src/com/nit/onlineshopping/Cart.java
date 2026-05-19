package com.nit.onlineshopping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Cart {
	
	List<Product> products =new ArrayList<Product>();
	
	//add the products in list
	public void addProduct(Product product) {
		products.add(product);
		System.out.println("Product added successfully");
	}
	
	//remove the product by using productId
	public void removeProduct(int productId) {
		boolean remove = products.removeIf(p->p.getProductId()==productId);
		if(remove) {
			System.out.println("One Product removed Successfully");
		}else {
			System.out.println("Product Id Not Found !");
		}
	}
	
	//Display the cart details
	public void displayCartItems() {
		if(products.isEmpty()) {
			System.out.println("Cart Is Empty");
			return;
		}
		for(Product product:products) {
			product.displayProductDetails();
		}
	}
	
	//calculate the total cart items
	
	public double calculateCartItems() {
		double totalAmount=0;
		double discount=0;
		double gst=0;
		for(Product product:products) {
			totalAmount+=product.calculateTotalPrice();
		}
		if(totalAmount>10000) {
			 discount =(totalAmount*10)/100;
			System.out.println("Actal Price\t:"+totalAmount);
			System.out.println("Discount Amount\t:"+discount);
			totalAmount=totalAmount-(totalAmount*10)/100;
			
		}
		gst=(totalAmount*18)/100;
		System.out.println("GST Amount\t:"+gst);
		double finalPayableAmount=totalAmount+gst;
		
		return finalPayableAmount;
	}
	
	public static void main(String[] args) {
		//creating the cart object
		Cart cart1 =new Cart();
		//create the multiple product objects
		Product product1 =new Product(1,"Laptop",50000,1);
		Product product2=new Product(2,"Mouse",500,2);
		Product product3 =new Product(3,"KeyBoard",2000,1);
		Product product4 =new Product(4,"LG-g8x thin q",23000,2);
		//add the product object into cart
		cart1.addProduct(product1);
		cart1.addProduct(product2);
		cart1.addProduct(product3);
		cart1.addProduct(product4);
		
		System.out.println("=======Cart Items Before Removing the Product==========");
		cart1.displayCartItems();
		System.out.println("======Cart Total Price=======");
		System.out.println("Cart Total Price:"+cart1.calculateCartItems());
		System.out.println("=======Cart Items After Removing the Product==========");
		cart1.removeProduct(4);
		System.out.println("Cart Total Price:"+cart1.calculateCartItems());
		cart1.displayCartItems();
		
	}
	


}
