package com.practise;

import java.util.Scanner;

public class TestPatternDemo2 {

	public static void main(String[] args) {
//		for (int i=1;i<=6;i++) {
//			for (int j=1;j<i;j++) {
//				System.out.print(" ");
//			}
//			for (int k=6;k>=i;k--) {
//				System.out.print(" *");
//			}
//			System.out.println();
//		}
//		
//		for (int i=1;i<=6;i++) {
//			for(int j=6;j>i;j--) {
//				System.out.print(" ");
//			}
//			for (int k=1;k<=i;k++) {
//				System.out.print(" *");
//			}
//			System.out.println();
//		}
		Scanner sc=new Scanner(System.in);
        System.out.println("enter a numer :");
        int s=sc.nextInt();
        for (int i=1;i<=s;i++){
            for (int j=1;j<=i;j++){
             System.out.print(" *");
            }
            
            for (int j=1;j<=2*(s-i);j++) {
            	System.out.println(" ");
            }
            
            for (int d=1;d<=s;d++) {
            	System.out.println("*");
            }
            System.out.println();
            
        }
        for (int i=1;i<=s;i++) {
        	for (int j=s;j>i;j--) {
        		System.out.print(" *");
        	}
        	System.out.println();
        }

	}

}
