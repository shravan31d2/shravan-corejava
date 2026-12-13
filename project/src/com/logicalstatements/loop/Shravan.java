package com.logicalstatements.loop;

import java.util.Scanner;

public class Shravan {

	public static void main(String[] args) {
		System.out.println("main method started");
//		for(int i=0;i<=20;i+=3) {
//			System.out.println((double)i);
//		}
//		
//        System.out.println("main method ended");
//        
//        for(int i=0;i<=50;i+=2) {
//			System.out.println(i);
//		}
        
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        int sum=0;
       
        
        for (int i=0;i<=n;i++) {
        	sum+=i;
        }
        	
        if (sum%3==0 && sum%5==0) {
        	System.out.println("divisible by 3 and 5");
        }else {
        	System.out.println("not divisible by 3 and 5");
        }
        
        
  
		
        System.out.println("main method ended");
	}

}
