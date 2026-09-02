package com.fundamentals;

public class ZoomCarRentals {
	
	 static double days=3;
	 
        void welcome_to_ZoomCarRentals() {
        	System.out.println("welcome to ZoomCarRentals");
        }
	    static double baserentalcost(double rentalrate) {
	    System.out.println("***************base rental cost**************");
		double rentalcost= rentalrate*days;
		System.out.println(rentalcost);
		return rentalcost;
	}
	
	    double totalcost(double shr,double insurance) {
	    System.out.println("***************total cost=rental cost+insurance fee***************");
		double totalCost=shr+insurance;
		System.out.println(totalCost);
		return totalCost;
		
	}
	
	static double insurancefee() {
		System.out.println("******************insurance fee*********************");
		double insurance=500;
		System.out.println(insurance);
		return insurance;
	}

	public static void main(String[] args) {
		System.out.println("ZoomCar Rentals");
		ZoomCarRentals c1=new ZoomCarRentals();
		c1. welcome_to_ZoomCarRentals();
	    double shr= c1.baserentalcost(1500);
	    double van= c1.insurancefee();
        c1.totalcost(shr,van);      
		

	}

}
