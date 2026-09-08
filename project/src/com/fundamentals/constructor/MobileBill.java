package com.fundamentals.constructor;

import java.util.Scanner;

public class MobileBill {
	String mobile_model;
	int quantity;
	double price;
	double deliverycharges;
	double mobilecost;
	double finalbill;
	MobileBill(){
		this("google pixel");
	}
	MobileBill(String mobile_model){
		this(mobile_model,5);
		
	}
	MobileBill(String mobile_model,int quantity){
		this(mobile_model,quantity,27000);
		
	}
	MobileBill(String mobile_model,int quantity,double price){
		this(mobile_model,quantity,price,150);
	}
	MobileBill(String mobile_model,int quantity,double price, double deliverycharges){
		this.mobile_model=mobile_model;
		this.quantity=quantity;
		this.price=price;
		this.deliverycharges=deliverycharges;
		
		mobilecost=price*quantity;
		finalbill=mobilecost+deliverycharges;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a mobile model:");
		String mobile=sc.nextLine();
		
		System.out.println("enter a mobile quantity:");
		int quantity=sc.nextInt();
		
		System.out.println("enter a delivery charges:");
		double deliverycharges=sc.nextDouble();
		
		System.out.println("enter a mobile price:");
		double price=sc.nextDouble();
		
		MobileBill mb=new MobileBill(mobile,quantity,price,deliverycharges);
		mb.display();
		
		
		

	}
	void display() {
		System.out.println("Model Model:"+mobile_model);
		System.out.println("Mobile Quantity:"+quantity);
		System.out.println("Delivery Charges:"+deliverycharges);
		System.out.println("Mobile Price:"+price);
		System.out.println("Mobile Cost:"+mobilecost);
		System.out.println("FinalBill:"+finalbill);
	}

}
