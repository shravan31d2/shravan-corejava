package com.fundamentals;

public class Emp1 {
	int id;
	String name;
	double salary;
	
	Emp1(){
		this(23,"lakshmi",50000);
		System.out.println("constructor method called");
	}
	
	Emp1(int id,String name,int salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public static void main(String[] args) {
		Emp1 e1=new Emp1(123,"shravan",75000);
		
		Emp1 e2=new Emp1();
		e1.display();
		
        e2.display();
	    
		
		
	
	}
	void display() {
		System.out.println("employee id:"+id);
		System.out.println("employee name:"+name);
		System.out.println("employee salary:"+salary);
		System.out.println("*******************************");
	}

}
