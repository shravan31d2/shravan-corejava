package com.Encapsulation;

public class TestEmployee {

	public static void main(String[] args) {
		Employee e1=new Employee();
//		directly accessing one class data into another class
//		wherever the data is private,we  cannot access the data outside of the classes
//		compile time error =The field Employee.id is not visible
		e1.setId(14);
		e1.setName("shravan");
		e1.setSal(70000);
		System.out.println(e1.getId());
		System.out.println(e1.getName());
		System.out.println(e1.getSal());

	}

}
