package com.fundamentals;

public class EmployeeDetails {
    String employeeName;
    double salary;
    String companyName;
    
    EmployeeDetails(String employeeName,double salary,String companyName){
    	System.out.println("constructor called");
    	this.employeeName=employeeName;
    	this.salary=salary;
    	this.companyName=companyName;
    }

	public static void main(String[] args) {
		EmployeeDetails e1=new EmployeeDetails("shravan",700000,"tata");
	
		e1.employeedetails();
		
	}
	void employeedetails() {
		System.out.println("employeename:"+employeeName);
		System.out.println("salary:"+salary);
		System.out.println("companyname:"+companyName);
	}

}
