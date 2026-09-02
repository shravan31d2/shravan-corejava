package com.fundamentals;

public class SwapNumbers {
	static int a=10;
	static int b=20;
	int temp=0;
	
	
	static  int p1=69;
	static int q1=47;
	

	public static void main(String[] args) {
		
		int temp=a;
		int a=b;
		int b=temp;
		System.out.println(a);
		System.out.println(b);
		 
		System.out.println("******using bitwise opeator*****");
		System.out.println("before swapping");
	    System.out.println(p1);
	    System.out.println(q1);
		
	
		 p1 = p1 ^ q1;
		 q1 = p1 ^ q1;
		 p1 = p1 ^ q1;
		
		
		System.out.println("after swapping");
		System.out.println(p1);
		System.out.println(q1);
		

	}

}
