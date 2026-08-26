package com.fundamentals;


public class Movie {
	int movieid;
	String moviename;
	String heroname;
	int availableseats;
	static String theatername="shravan's IMAX";
	static String managername="shravan";
	
	void displaymoviedetails() {
		System.out.println("MovieID:"+movieid);
		System.out.println("MovieName:"+moviename);
		System.out.println("HeroName:"+heroname);
		System.out.println("AvailableSeats:"+availableseats);
		
	}
	
	void bookseat() {
		availableseats--;
	}
	 static void displaytheaterdetails() {
		 System.out.println("**************** TheaterDetails************");
		 System.out.println("TheaterName:"+theatername);
		 System.out.println("ManagerName:"+managername);
		  }
	 
	 static void changemanager(String newmanagername) {
		managername=newmanagername;
	 }
	

	public static void main(String[] args) {
		Movie m1=new Movie();
		Movie m2= new Movie();
		
		m1.movieid=111;
		m1.moviename="businessman";
		m1.heroname="maheshbabu";
		m1.availableseats=69;
		m1.displaymoviedetails();
		Movie.changemanager("sandhya");
		Movie.displaytheaterdetails();
		m1.bookseat();
		m1.displaymoviedetails();
		
		
		
		
		m2.movieid=222;
		m2.moviename="varanasi";
		m2.heroname="maheshbabu";
		m2.availableseats=500;
		m2.displaymoviedetails();
		Movie.displaytheaterdetails();
		m2.bookseat();
		System.out.println( "*******************updated details of movie 2*******************");
		m2.displaymoviedetails();
	
		
		

	}

}
