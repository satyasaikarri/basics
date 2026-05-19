package com.nit.methods;

public class Mobile {

	String name = "OnePlus13";
	double price = 60000;
	String color = "Black";
	String ram = "12 GB";
	long MobileNumber = 9876543210l;

	public void calling() {
		System.out.println("We can do voice calling.");
	}

	public static void chating(String message) {
		System.out.println("Hi how are you doing today....!");
	}

	public static void main(String[] args) {

		Mobile mob1 = new Mobile();
		mob1.calling();
		chating("hai");
		System.out.println("=============================================");
		System.out.println("Mobile name\t:"+mob1.name);
		System.out.println("Mobile price\t:"+mob1.price);
		System.out.println("Mobile color\t:"+mob1.color);
		System.out.println("Mobile ram\t:"+mob1.ram);
		System.out.println("Mobile MobileNumber\t:"+mob1.MobileNumber);
		System.out.println("=============================================");

	}

}
