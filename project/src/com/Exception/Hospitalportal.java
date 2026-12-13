package com.Exception;


import java.util.Scanner;

class InvalidPatientIdException extends Exception{
	InvalidPatientIdException(String msg){
		super(msg);
	}
}

class InvalidReasonException extends Exception{
	InvalidReasonException(String msg){
		super(msg);
	}
}

class InvalidAmountException extends Exception{
	InvalidAmountException(String msg){
		super(msg);
	}
}
	
public class Hospitalportal {
	String patient_id;
	String reason;
	double amount;
	
	
	public Hospitalportal(String patient_id,String reason,double amount) {
		this.patient_id=patient_id;
		this.reason=reason;
		this.amount=amount;
	}
	
	void validate() throws InvalidPatientIdException,InvalidReasonException,InvalidAmountException {
		 if (patient_id == null || patient_id.length()!=6 || !patient_id.matches("[A-Z]{4),[0-9] {4}") {
	            throw new InvalidPatientIdException("Patient ID cannot be empty.");
	        }

	        if (reason == null || reason.trim().isEmpty()) {
	            throw new InvalidReasonException("Reason for sickness cannot be null or empty.");
	        }

	        if (amount <= 0) {
	            throw new InvalidAmountException("Amount must be greater than zero.");
	        }
	        System.out.println("Patient Details Accepted");
	}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
		System.out.println("Enter a Patient_id:");
	    String patient_id = sc.nextLine();
		
		System.out.println("Enter a reason of Sick:");
		String reason = sc.nextLine();
		
		System.out.println("Enter a Amount to pay:");
		double amount = sc.nextDouble();
		
		 Hospitalportal h =
                 new Hospitalportal(patient_id, reason, amount);

         h.validate();
		
		}catch (InvalidPatientIdException e) {
			System.err.println(e.getMessage());
		}catch (InvalidReasonException  e) {
		    System.err.println(e.getMessage());
		}catch (InvalidAmountException e) {
			System.err.println(e.getMessage());
		}
		sc.close();	
	
	}
	
}
	
   


