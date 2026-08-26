package com.fundamentals;

import java.math.BigDecimal;
import java.math.BigInteger;

public class StudentDetails {
//	byte
//	short 
//	int 
//	float
//	double
//	long
//	boolean
//	char
	
	String studentName;
	int age;
	short admissionYear;
	String RollNumber;
	long MobileNumber;
	float AttendencePercentage;
	long TotalFees;
	char Grade;
	boolean Pass/Failstatus;
	BigDecimal studentID;
	double FeePaid;
	

	public static void main(String[] args) {
		StudentDetails s=new StudentDetails();
	      s.studentName="shravan";
	      s.admissionYear=2022;
	      s.RollNumber="225D1A0514";
	      s.MobileNumber=8828345374l;
	      s.AttendencePercentage=98f;
	      s.TotalFees=700000l;
	      s.Grade='A';
	      s.Pass/Failstatus='Pass';
	      

	}

}
