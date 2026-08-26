package com.fundamentals;


class Student1{
	String name;
	String job;
	Address address;
}
class Address{
	String city;
	String state;
	String country;	
}

public class CoreJava2508 {

	public static void main(String[] args) {
		Student1 s1= new Student1();
		s1.name="shravan";
		s1.job="devloper";
		s1.address= new Address();
		
		System.out.println(s1.name);
		System.out.println(s1.job);
		System.out.println(s1.address);
		
		s1.address.city="hyderabad";
		s1.address.state="telanagana";
		s1.address.country="india";
		
		System.out.println(s1.address.city);
		System.out.println(s1.address.state);
		System.out.println(s1.address.country);
		

	}

}
