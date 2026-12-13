package com.fundamentals.constructor;

import java.util.Scanner;

public class Railway {
	
	String passangerName;
	int age;
	String source;
	String destination;
	
	Railway(){
		this("unknown");
	}
	
	Railway(String passangerName){
		this(passangerName,0);	
	}
	
	Railway(String passangerName,int age){
		this(passangerName,age,"unknown");
	}
	
	Railway(String passangerName,int age,String source){
		this(passangerName,age,source,"unknown");
	}
	
	Railway(String passangerName,int age,String source,String destination){
		this.passangerName=passangerName;
		this.age=age;
		this.source=source;
		this.destination=destination;
	}
	
	
	class Ticket extends Railway{
		
		 int numberoftickets;
	     double ticketprice;
	     
	     Ticket(){
	    	 this(0);
	     }
	     Ticket(int numberoftickets){
	    	 this(numberoftickets,0);
	     }
	     Ticket(int numberoftickets,double ticketprice){
	    	 this.numberoftickets=numberoftickets;
	    	 this.ticketprice=ticketprice;
	     }
	
		Ticket(String passangerName,int age,String source,String destination,int numberoftickets,double ticketprice){
		
			super(passangerName,age,source,destination);
			
		}
		
			
		}

	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Passanger Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter a Passanger Age:");
		int age=sc.nextInt();
		
		System.out.println("Enter a Passanger Source:");
		String source=sc.nextLine();
		
		System.out.println("Enter a Passanger Destination:");
		String destination=sc.nextLine();
		
		System.out.println("Enter a Number Of Tickets:");
		String numberoftickets=sc.nextLine();
		
		
		System.out.println("Enter a Ticket Price:");
		String ticketprice=sc.nextLine();
		
		
		Ticket t=new Ticket(name,age,source,destination,numberoftickets,ticketprice);
		t.bookticket();
		t.displaybookingdetails();

	}
	void bookticket() {
		 double totalprice=
		 System.out.println(totalprice);
	}
	void displaybookingdetails() {
		 System.out.println("Passenger Name  : " + passangerName);
	        System.out.println("Age             : " + age);
	        System.out.println("Source          : " + source);
	        System.out.println("Destination     : " + destination);
	        System.out.println("Number of Tickets: " + numberoftickets);
			System.out.println("Price per Ticket: ₹" + ticketprice);
	}
	  

}
