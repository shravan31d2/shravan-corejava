package com.fundamentals;

public class LoanManagement {
	String customerName;
    double loanamount;
	double interestRate;
	double loantenure;
	
	    double calculateInterest(double loanamount,double interestRate,double loantenure){
	    System.out.println("************calculate interest*************");	
		double interest=loanamount*interestRate*loantenure/100;
		System.out.println(interest);
		return interest;
	}
	
	    double calculateTotalAmount(double shra){
	    System.out.println("***********caculate total amount**************");
		double totalamount=loanamount+shra;
		System.out.println(totalamount);
		return totalamount;
			
	}
	double calculateMonthlyEMI(double totalamount) {
		System.out.println("***************calculate monthly emi***************");
		double monthlyemi=totalamount/loantenure;
		System.out.println(monthlyemi);
		return monthlyemi;
	}
	
	void displayLoanSummary(double interest,double totalamount,double monthlyemi){
		System.out.println("******************displayloansummay********************");
		System.out.println("customername:"+customerName);
		System.out.println("loan amount:"+loanamount);
		System.out.println("interest rate:"+interestRate);
		System.out.println("loan tenure:"+loantenure);
		System.out.println("interest:"+interest);
		System.out.println("totalamount:"+totalamount);
		System.out.println("EMI:"+monthlyemi);

	}
	

	public static void main(String[] args) {
		LoanManagement l1=new LoanManagement();
		l1.customerName="shravan";
	    l1.loanamount=100000;
		l1.interestRate=2;
		l1.loantenure=36;
	    double shra=l1.calculateInterest(100000,2,36);
        double rav= l1.calculateTotalAmount(shra);
        double an=l1.calculateMonthlyEMI(rav);
        l1.displayLoanSummary(shra,rav,an);
	}

}
