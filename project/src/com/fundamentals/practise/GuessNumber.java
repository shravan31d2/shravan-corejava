package com.fundamentals.practise;
import java.util.Random;
import java.util.Scanner;

public class GuessNumber {

	public static void main(String[] args) {
		Random rd=new Random();
		int num=rd.nextInt(1,11);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Guess a number between 1 to 10");
		
		for(int i=0;i<3;i++) {
			System.out.println("Enter your Guess:");
			int n1=sc.nextInt();
			
			if(n1==num) {
				System.out.println("congratulations..your guess number is correct");
				break;
				
			}else {
				if(i==2) {
					System.out.println("you lost the game");
					System.out.println("correct answer is :"+num);
				}else {
				System.out.println("wrong guess! try again");
			}
			
		  }
	   }
	   sc.close();

	}

}
