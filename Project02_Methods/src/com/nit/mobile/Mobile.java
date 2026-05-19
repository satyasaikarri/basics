package com.nit.mobile;

public class Mobile {
	String brand ;
	double price;
	String storage;
	
	 public Mobile(String brand ,double price,String storage) {
		 this.brand=brand;
		 this.price=price;
		 this.storage=storage;
	 }
	 
	public void display() {
		System.out.println("=======Mobile Information===========");
		System.out.println("Mobile Name\t:"+brand);
		System.out.println("Mobile price\t:"+price);
		System.out.println("Mobile storage\t:"+storage);
	}
	public static void main(String[] args) {
		Mobile mobile1 = new Mobile("LG g8x thin q",23000,"128GB");
		mobile1.display();
		Mobile mobile2 = new Mobile("Apple 16 pro Max",180000,"128GB");
		mobile2.display();
		
		
		
		
		
	}

}
