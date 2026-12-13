package com.fundamentals.practise;

import java.util.Scanner;

public class MovieTicketBooking {

	public static void main(String[] args) {
		System.out.println("**********WELCOME TO CINEWORLD**************");
		System.out.println("****************MOVIE MENU******************");
		System.out.println("1.paradise \n2.varanasi \n3.spirit \n4.fauzi");
		Scanner sc=new Scanner(System.in);
		double totalprice=0;
		double numberoftickets=0;
		String raone=" ";
		
		
		
		do {
		System.out.println("Enter a Movie:");
		String movie=sc.next();
		System.out.println("Enter Number Of Tickets:");
		numberoftickets=sc.nextInt();
		
		switch(movie) {
		case "paradise"->{
			System.out.println("Welcome to paradise movie");
			System.out.println("Enter a Catergory:");
			String category=sc.next();
			
			switch(category) {
			case "pla"->{
				double paradiseprice=350;
				totalprice+=paradiseprice*numberoftickets;
				System.out.println("Platinum Ticket per each:"+paradiseprice);
				
			}
			case "sil"->{
				double paradiseprice=250;
				totalprice+=paradiseprice*numberoftickets;
				System.out.println("Silver Ticket per each:"+paradiseprice);
			
			}
			case "gol"->{
				double paradiseprice=200;
				totalprice+=paradiseprice*numberoftickets;
				System.out.println("Gold Ticket per each:"+paradiseprice);
		    }
		    default-> System.out.println("Entered Movie Category is not Availabe");	
	      }
	}
		case "varanasi"->{
			System.out.println("Welcome to Varanasi Movie");
			System.out.println("Enter a Catergory");
			String category=sc.next();
			
			switch(category) {
			case "pla"->{
				double varanasiprice=350;
				totalprice+=varanasiprice*numberoftickets;
				System.out.println("Platinum Ticket per each"+varanasiprice);
				
			}
			case "sil"->{
				double varanasiprice=250;
				totalprice+=varanasiprice*numberoftickets;
				System.out.println("Silver Ticket per each"+varanasiprice);
			
			}
			case "gol"->{
				double varanasiprice=200;
				totalprice+=varanasiprice*numberoftickets;
				System.out.println("Gold Ticket per each:"+varanasiprice);
		    }
		    default-> System.out.println("Entered Movie Category is not Availabe");	
	      }
			
		}
		case "spirit"->{
			System.out.println("Welcome to Spirit Movie");
			System.out.println("Enter a Catergory:");
			String category=sc.next();
			
			switch(category) {
			case "pla"->{
				double spiritprice=350;
				totalprice+=spiritprice*numberoftickets;
				System.out.println("Platinum Ticket per each:"+spiritprice);
				
			}
			case "sil"->{
				double spiritprice=250;
				totalprice+=spiritprice*numberoftickets;
				System.out.println("Silver Ticket per each:"+spiritprice);
			
			}
			case "gol"->{
				double spiritprice=200;
				totalprice+=spiritprice*numberoftickets;
				System.out.println("Gold Ticket per each:"+spiritprice);
		    }
		   default-> System.out.println("Entered Movie Category is not Availabe");	
	      }
		}case "fauzi"->{
			System.out.println("Welcome to Fauzi Movie");
			System.out.println("Enter a Catergory:");
			String category=sc.next();
			
			switch(category) {
			case "pla"->{
				double fauziprice=350;
				totalprice+=fauziprice*numberoftickets;
				System.out.println("Platinum Ticket per each:"+fauziprice);
				
			}
			case "sil"->{
				double fauziprice=250;
				totalprice+=fauziprice*numberoftickets;
				System.out.println("Silver Ticket per each:"+fauziprice);
			
			}
			case "gol"->{
				double fauziprice=200;
				totalprice +=fauziprice*numberoftickets;
				System.out.println("Gold Ticket per each:"+fauziprice);
		    }
		    default-> System.out.println("entered movie category is not availabe");	
	      }
			
		}
		default->System.out.println("entered movie is not available");
		
	}
		System.out.println("do you want to continue booking tickets");
		raone=sc.next();

}while(raone.equalsIgnoreCase("yes"));
		System.out.println("Your Total Bill To Pay:"+totalprice);
		
	}
	
}
