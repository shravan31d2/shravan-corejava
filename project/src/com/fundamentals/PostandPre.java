package com.fundamentals;
import java.util.Scanner;

public class PostandPre {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("eneter a first number:");
		int x=sc.nextInt();
		System.out.println(x);
		
		System.out.println("enter a second number:");
		int y=sc.nextInt();
		System.out.println(y);
		
		
     	System.out.println("final result1:"+(x++ - --y - x + y - x-- + y--));
        System.out.println(("final result2:"+((x + y) - --x + (x + 1) - y-- + x--)));
        System.out.println(("final result3:"+ (x^2 + (--y)^2 - (x++)^2- y++ + x-- + y--));
        System.out.println(("final result4:"+((x++ * 2) - (y - 2) + ((x--)- 4) + (y++ * 4));
	}

}
