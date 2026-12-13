package com.fundamentals.practise;

public class Shravan {
	String name;
	int age;
	double salary; 
	
	Shravan(){
//		name="shravan";
//		age=23;
//		salary=70000;
		System.out.println("no-arg constructor");
	}
		
	Shravan(String name,int age,double salary){
		this.name=name;
		this.age=age;
		this.salary=salary;
		System.out.println("parameterized constructor");

	}

	public static void main(String[] args) {
		System.out.println("main method started");
//		Shravan s= new Shravan();
//		System.out.println(s.name);
//		System.out.println(s.age);
//		System.out.println(s.salary);
//		s.show();
//		Shravan s1= new Shravan();
//		System.out.println(s1.name);
//		System.out.println(s1.age);
//		System.out.println(s1.salary);
		Shravan s2=new Shravan("sandhya",18,1500);
		System.out.println(s2.name);
    	System.out.println(s2.age);
    	System.out.println(s2.salary);
		
	}
//	void show() {
//		System.out.println("name:"+name);
//		System.out.println("age:"+age);
//		System.out.println("salary:"+salary);
//		System.out.println("*****************************");
//	}

}
