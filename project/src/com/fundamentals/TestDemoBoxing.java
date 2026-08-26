package com.fundamentals;

public class TestDemoBoxing {
//	int age;
//	int salary;
//	int marks;

	public static void main(String[] args) {
        System.out.println("***************autoboxing******************");
		int a = 10;
		Integer i = a;
		System.out.println(a);
		System.out.println(i);
		
		System.out.println("*****************auto unboxing*****************");
		Integer i2=100;
		int i3=i2;
		System.out.println(i2);
		System.out.println(i3);
		
		
		System.out.println("*************integer literals*************");
		int a1=1123;
		int a2=1230;
		int a3=0123;
		int a4=00;
		int a5=0x231;
		int a6=0b11100111;
		
		System.out.println(a1); 
		System.out.println(a2);
		System.out.println(a3);//integral octal literal  starts with zero,octal no base 8-->0 to 7
		System.out.println(a4);
		System.out.println(a5);//integral hexa-decimal literal starts with 0x
		System.out.println(a6);//integral binary literal start a number with 0b,base 0,1
		
		System.out.println("**********binary literals*************");
		 
		float f1=0123;
		float f2=0x123f;
		double d1=123d;
		double d2=0x123d;
		System.out.println(f1);
		System.out.println(f2);
		System.out.println(d1);
		System.out.println(d2);
		System.out.println("**********char literals***********");
		char c1='A';
		char c2=65;
		char c3='\u0040';
		char c4='\ufaaa';
		System.out.println("it is used for data encoding and decoding");
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		
		System.out.println("********boolean literals***********");
		boolean status=true;// it is only allow true or false not any numeric numbers and any binary values
		if(status) {
			System.out.println("not good");
		}else {
			System.out.println("good");
		}
		
		System.out.println("****************string literals********************");
		String s1="shravan";
		String s2=new String("sandhya");
	//	String s3='\u0040'; Type mismatch: cannot convert from char to String
		System.out.println(s1);
		System.out.println(s2);
	
		System.out.println("*******************null literals********************");
		String s5=null;
		s5=new String("shravan");
		
		System.out.println(s5);
	

	}

}
