package com.nit.hotelbookingsystem;

public class HotelRoom {
	
			String guestName;
			String roomType;
			int daysStayed;
			public HotelRoom(String guestName,String roomType,int daysStayed) {
				this.guestName=guestName;
				this.roomType=roomType;
				this.daysStayed=daysStayed;
			}
			
			
			public double calculateBill(String roomType) {
				if(roomType.equalsIgnoreCase("Standard")){
					return daysStayed* 2000;
				}else if(roomType.equalsIgnoreCase("Deluxe")) {
					return  daysStayed*4000;
				}else {
					return daysStayed*7000;
				}
			}
			
			
			public void display() {
				System.out.println("=======Welcome to Hotel Commit========");
				System.out.println("Guest Name\t:"+guestName);
				System.out.println("Guest roomType\t:"+roomType);
				System.out.println("Guest daysStayed\t:"+daysStayed);
				System.out.println("=========Thank You Visit Again==========");
			}
			

	public static void main(String[] args) {
		
		HotelRoom room1 =new HotelRoom("Karri Satya Sai","Deluxe",4);
		room1.display();
		System.out.println("Total Amount \t:"+room1.calculateBill("Deluxe"));
		HotelRoom room2 =new HotelRoom("Karri Satya Sai Friend","Deluxe",4);
		room2.display();
		System.out.println("Total Amount \t:"+room2.calculateBill("Deluxe"));
		System.out.println();
		System.out.println("=============================================");
		System.out.println();
		HotelRoom room3=new HotelRoom("AAAA","Suite",2);
		room3.display();
		System.out.println("Total Amount \t:"+room3.calculateBill("suite"));
		HotelRoom room4 =new HotelRoom("BBBB","standard",4);
		room2.display();
		System.out.println("Total Amount \t:"+room4.calculateBill("standard"));
		
		
		
		
		
		
		
			
	}

}
