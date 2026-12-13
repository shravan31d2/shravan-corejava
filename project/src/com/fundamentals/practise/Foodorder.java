package com.fundamentals.practise;

import java.util.Scanner;

public class Foodorder {
	static void menu() {
	System.out.println("**********welcome to Food Stall***************");
	System.out.println("***************FOOD MENU************");
	System.out.println("1.pizza \n2.burger \n3.biryani \n4.noodles \n"); 
	}

	public static void main(String[] args) {
		menu();
//		System.out.println("**********welcome to Food Stall***************");
//		System.out.println("***************FOOD MENU************");
//		System.out.println("1.pizza \n2.burger \n3.biryani \n4.noodles \n"); 
		Scanner sc=new Scanner(System.in);
		double total=0;
		int quantity=0;
		String rav=" ";
		
		do {
			System.out.println("enter a item:");
			String item=sc.next();
			System.out.println("enter a  quantity:");
			quantity=sc.nextInt();
			
			
			switch(item) {
			case "pizza"-> {
				System.out.println("your ordered pizza");
				double pizzaprice =100;
				total=total+pizzaprice*quantity;
			}
			case "burger"-> {
				System.out.println("your ordered burger ");
				double burgerprice=70;
				total=total+burgerprice*quantity;
			}
			case "biryani"-> {
				System.out.println("your ordered biryani");
				double biryaniprice =200;
				total=total+biryaniprice*quantity;
			}
			case "noodles"-> {
				System.out.println("your ordered noodles ");
				double noodlesprice =120;
				total=total+noodlesprice*quantity;
			}
			default -> System.out.println("you orderd item is not available right now");
			}
			System.out.println("do you want to continue ordering the items");
			rav=sc.next();
			
		}while(rav.equalsIgnoreCase("yes"));
		System.out.println("your total bill to pay:"+total);

	}

}
