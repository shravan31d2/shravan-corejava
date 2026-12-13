package com.fundamentals.constructor;

public class Person {
	int id;
	String name;
	double salary;
	
	Person(){
		this(14);
	}
	
	Person(int id){
		this(id,"shravan");
	} 
	Person(int id,String name){
		this(id,name,50000);
	}
	Person(int id,String name,double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}

	public static void main(String[] args) {
     Person p=new Person();
     p.display();

	}
        void display() {
		System.out.println("id:"+id);
		System.out.println("name:"+name);
		System.out.println("salary:"+salary);
	}

}
//class Employee extends Person{
//	Employee(int id,String name,double salary){
//		super(id,name,salary);
//		System.out.println("Employee class called");
//	}
//	public static void main(String[] args) {
//		Employee e1=new Employee(14,"shravan",50000);
//		e1.display();
//		
//		
//	}
//	void display() {
//		System.out.println("id:"+id);
//		System.out.println("name:"+name);
//		System.out.println("salary:"+salary);
//	}
//}