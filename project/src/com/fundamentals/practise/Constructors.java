package com.fundamentals.practise;

public class Constructors {
	int age;
	String name;
	String location;
	
	Constructors(){
		System.out.println("*****no arg constructor called*****");
		age=23;
		name="shravan";
		location="Lingalaghanpur";
	}
	
	Constructors(int age,String name,String location){
		System.out.println("*****parameterized constructor called*****");
		this.age=age;
		this.name=name;
		this.location=location;
	}

	public static void main(String[] args) {
		Constructors c=new Constructors();
		c.show();
		
		Constructors c1=new Constructors(18,"sandhya","jangaon");
		c1.show();
		

	}
	void show() {
		System.out.println("name of the student:"+name);
		System.out.println("age of the student:"+age);
		System.out.println("location of the student:"+location);
	}

}
