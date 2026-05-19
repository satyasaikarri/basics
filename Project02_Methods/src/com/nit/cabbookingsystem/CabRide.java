package com.nit.cabbookingsystem;

public class CabRide {

	String customerName="Satya Sai Karri";
	int distance=400;
	double pricePerKm=10;
	double fareAmount;
	
	
	public double calculateFare() {
		if(distance>=50) {
			double discountAmount=(distance*pricePerKm*5)/100;
			System.out.println("Total Amount Before Discount\t:"+(distance*pricePerKm));
			System.out.println("Discount Amount\t\t\t:"+discountAmount);
			fareAmount=(distance*pricePerKm)-discountAmount;
			System.out.println("TotalFare After discount\t:"+fareAmount);
	
		}else {
			fareAmount=distance*pricePerKm;
			System.out.println("Total Amount\t\t\t:"+fareAmount);
		}
		return fareAmount;
	}
	public void customerInformation() {
		System.out.println("===============Passenger Infomation=============");
		
		System.out.println("Customer Name\t\t\t:"+customerName);
		System.out.println("Customer Distance to travel\t:"+distance);
		
	
	}

	public static void main(String[] args) {
		
		CabRide ride1 =new CabRide();
		ride1.customerInformation();
		
		 ride1.calculateFare();
		
		
		

	}

}
