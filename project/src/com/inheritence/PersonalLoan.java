package com.inheritence;

import java.util.Scanner;

public class PersonalLoan {
	
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("welcome to xxx Bank");
		
		PersonalLoan p=new PersonalLoan();
		
		double sal=p.getEmployeeSalary();
		int cib=p.getCibilScore();
		
		if (sal>=100000.00 && (cib>=300 && cib<=900)) {
			System.out.println("good to know lets start the remaining process");
			if (p.isAadharvalid() && p.isPanvalid() && p.isphonenumber()) {
				System.out.println("congratuations !! your loan got approved !!");
				System.out.println("personal loan roi is:"+ p.getROT());
			}else {
				System.out.println("something went wrong with your personal data");
			}
		}else {
			System.out.println("your loan got rejected...Please try again");
		}

	}
	double getEmployeeSalary() {
		System.out.println("Enter your salary :");
		double salary=sc.nextDouble();	
		return salary;
	}
	 int getEmployeeAge() {
		 System.out.println("Enter your Age:");
		 int age=sc.nextInt();
		 return age;
	 }
	 int getCibilScore() {
		 System.out.println("Enter your Cibil Score:");
		 int cibil=sc.nextInt();
		 return cibil;
	 }
	 int getROT() {
		 double rot=0;
		 int cibil=getCibilScore();
		 if(cibil<=900 && cibil>800) {
			 System.out.println("Excellent");
			 rot=9.0;
		 } else if(cibil>770 && cibil<=800) {
			 System.out.println("very good");
			 rot=9.3;
		 }else if(cibil>700 && cibil<=770) {
			 System.out.println("very good");
			 rot=10.3;
		 } else if(cibil>600 && cibil<=700) {
			 System.out.println("good");
			 rot=12.5;
		 }
		 else if(cibil>300 && cibil<=600) {
			 System.out.println("poor");
		 }
		 else {
			 System.out.println("invalid cibil score");
		 }
		 return cibil;
	 }
	 boolean isAadharvalid() {
		 System.out.println("Enter your adhar card number:");
		 String aadhar=sc.next();
		 boolean aadharstatus=aadhar.matches("[2-9]{1}[0-9]{11}");
		 return aadharstatus;
	 }
	 boolean isPanvalid() {
		 System.out.println("Enter your pancard number");
		 String pan=sc.next();
		 boolean panstatus=pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
		 return panstatus;
	 }
	 boolean isphonenumber() {
		 System.out.println("Enter your phone number:");
		  String phone=sc.next();
		  boolean phonenumberstatus=phone.matches("[6-9]{1}[0-9]{9}");
		  return phonenumberstatus;
	 }
	 

}
