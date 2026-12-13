package com.fundamentals.practise;

import java.util.Scanner;

public class ShoppingCartSystem {
	static double Laptop=50000;
	static double Headphones=2000;
	static double Keyboard=1500;
	static double Mouse=800;
	
	static void products() {
		System.out.println("Laptop-₹"+Laptop);
		System.out.println("Headphones-₹"+Headphones);
		System.out.println("Keyboard-₹"+Keyboard);
		System.out.println("Mouse-₹"+Mouse);
	}

	public static void main(String[] args) {
		System.out.println("***********SHOPPING MENU************");
		products();
		Scanner sc=new Scanner(System.in);
		double total_bill=0;
		String shra=" ";
		
		
		do {
		System.out.println("Enter a Product:");
		String product=sc.next();
		System.out.println("Enter a Quantity:");
		double quantity=sc.nextDouble();
		
		switch(product.toLowerCase()) {
		case "laptop"->{
			System.out.println("Each Laptop price is:"+Laptop);
			total_bill+=Laptop*quantity;
		}
		case "headphones"->{
			System.out.println("Each Headphones price is:"+Headphones);
			total_bill+=Headphones*quantity;
		}
		case "keyboard"->{
			System.out.println("Each Keyboard price is:"+Keyboard);
			total_bill+=Keyboard*quantity;
		}
		case "mouse"->{
			System.out.println("Each Mouse price is:"+Mouse);
			total_bill+=Mouse*quantity;
		}
		default->System.out.println("Entered product is not Available");
		}
		System.out.println("do you want to continue to purchase product");
		shra=sc.next();
			
	}while(shra.equalsIgnoreCase("yes"));
	System.out.println("Your Total Bill To Pay:"+total_bill);
	
	}
	

}
