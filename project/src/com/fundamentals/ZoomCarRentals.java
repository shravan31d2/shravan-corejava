package com.fundamentals;

public class ZoomCarRentals {
	
	int days=3;
	 
	double baserentalcost(int rentalrate) {
		double rentalcost= rentalrate*days;
		System.out.println(rentalcost);
		return rentalcost;
	}
	
	double totalcost() {
		return days;
		
	}
	
	static double insurancefee(double insurance) {
		double insurance=500;
		return insurance;
	}

	public static void main(String[] args) {
		

	}

}
