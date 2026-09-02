package com.fundamentals;

public class ExceptionHandling {

	public static void main(String[] args) {
		 try{
		        int a=10;
		        int b=0;
		        int result=a/b;
		        System.out.println(result);
		        }
		        
		        catch(ArithmeticException s){//arithmetic exception--> type of exception that causes initially,s-->variable /reference that stores the exception object
		            System.out.println("cannot divide by zero");
		        }
		        finally{
		            System.out.println("finally block executed");
		        }

	}

}
