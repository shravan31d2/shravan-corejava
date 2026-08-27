package com.fundamentals;

import java.util.Scanner;

public class BalanceDetails {
	// double balance = 15000;
	static double balance=10000;

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	    showbalance();
	    
		System.out.println("enter a deposit amount:");
		double deposit = sc.nextDouble();
		showdeposit(deposit);
	

		System.out.println("enter a withdraw amount:");
		double withdraw = sc.nextDouble();
		showwithdraw(withdraw);
	
	
		
		sc.close();

	}

	void showdeposit(double amount) {
		balance = balance + amount;
		System.out.println("Deposit balance:" + amount);
	    showbalance();
	}

	void showwithdraw(double amount1) {
		balance = balance - amount1;
		System.out.println("Withdraw amount:" +amount1);
		showbalance();
	

	}

	  void showbalance() {
		System.out.println("Total balance:" + balance);
		System.out.println("Thank you");
	}

}
