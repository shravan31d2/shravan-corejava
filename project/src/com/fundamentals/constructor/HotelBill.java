package com.fundamentals.constructor;

import java.util.Scanner;

public class HotelBill {
	String room;
	int days;
	double price;
	double charges;
	double roomcost;
	double finalbill;
	double foodcharges;
	
	HotelBill(){
		this("luxury");
	}
	
	HotelBill(String room){
		this(room,5);
	}
	HotelBill(String room,int days){
		this(room,days,15000);	
	}
	HotelBill(String room,int days,double price){
		this(room,days,price,1200);
	}
	HotelBill(String room,int days,double price,double charges){
		this.room=room;
		this.days=days;
		this.price=price;
		this.charges=charges;
		foodcharges=days*charges;
		roomcost=price*days;
		finalbill=roomcost+foodcharges;
	
	}
	void display() {
		System.out.println("Room Type:"+room);
		System.out.println("Number Of Days:"+days);
		System.out.println("Room Price:"+price);
		System.out.println("Food Charges per day:"+charges);
		System.out.println("Food Charges:"+foodcharges);
		System.out.println("Room Cost:"+roomcost);
		System.out.println("Final Bill:"+finalbill);
		
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER ROOM TYPE:");
		String room=sc.nextLine();
		
		System.out.println("ENTER NUMBER OF DAYS:");
	    int days=sc.nextInt();
	  
	    System.out.println("ENTER ROOM PRICE:");
	    double price=sc.nextDouble();
	  
	    System.out.println("ENTER FOOD CHARGES:");
	    double charges=sc.nextDouble();
	  
	    
	    HotelBill h=new HotelBill(room,days,price,charges);
	    h.display();

	}

}
