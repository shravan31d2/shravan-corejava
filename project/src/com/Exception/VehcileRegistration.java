package com.Exception;

import java.util.Scanner;


class InvalidLicenseNumberException  extends Exception {
	InvalidLicenseNumberException (String msg) {
        super(msg);
    }
}
    
class InvalidAgeForRegistratonException extends Exception {
	InvalidAgeForRegistratonException(String msg) {
            super(msg);
        }
}
        
class  DrivingTestNotQualifiedException  extends Exception {
	 DrivingTestNotQualifiedException(String msg) {
                super(msg);
            }
}
            

class InsufficientAmountException  extends Exception {
	InsufficientAmountException(String msg) {
                    super(msg);
                }
}
                
                
public class VehcileRegistration {
	int customerAge;
    String licenseNumber;
	boolean isDriveTestQualified;
	double amount;
	
	public VehcileRegistration(int customerAge, String licenseNumber,boolean isDriveTestQualified,double amount) {
		this.customerAge = customerAge;
		this.licenseNumber = licenseNumber;
		this.isDriveTestQualified = isDriveTestQualified;
		this.amount = amount;
		
	}
	
	void validate() throws  InvalidLicenseNumberException ,InvalidAgeForRegistratonException, DrivingTestNotQualifiedException,InsufficientAmountException{
		
		if(customerAge<18){
			throw new InvalidAgeForRegistratonException("Age must be 18 or above to get a license");
		}
		
		if(!licenseNumber.matches("[0-9]{6}")){
			throw new InvalidLicenseNumberException("the license number must be 6 digis");
		}
		if(amount<1500) {
		    throw new  InsufficientAmountException("amount must be 1500 or more");
		}
		if(!isDriveTestQualified) {
	       throw new  DrivingTestNotQualifiedException("Driving license not qualified");
		}
		System.out.println("Vehcile Registration has been successfully");
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
		System.out.println("Enter your Age:");
		int customerAge = sc.nextInt();
		
		System.out.println("Enter Your License Number:");
		sc.nextLine();
		String licenseNumString = sc.nextLine();	
		
		System.out.println("Enter Amount:");
		double amount = sc.nextDouble();
		
		System.out.println("Enter isDriveTestQualified:");
		boolean isDriveTestQualified = sc.nextBoolean();
		
		VehcileRegistration v = new VehcileRegistration(customerAge, licenseNumString, isDriveTestQualified, amount);
		v.validate();
		}catch(InvalidLicenseNumberException e) {
			System.err.println(e.getMessage());
		}catch(InvalidAgeForRegistratonException e){
			System.err.println(e.getMessage());
		}catch( DrivingTestNotQualifiedException e) {
			System.err.println(e.getMessage());
		}catch(InsufficientAmountException  e) {
			System.err.println(e.getMessage());
		}
		sc.close();
		
	}
     
}
