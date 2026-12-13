package com.fundamentals.practise;

public class Practise {
////	static String s1="java";
////	static String s2="java";
//	static String s3= new String("paradise");
//	static String s4="paradise";
//	static String s5=s4.intern();	
//	static String s6=s3.intern();
	 

	public static void main(String[] args) {
		 String name="shravan07";
		 int count=0;
		
	//
//		System.out.println(s5==s4);
//		System.out.println(s6==s3);
//		System.out.println(s3==s4);
////		System.out.println(s3.equals(s4));
     for(int i=0;i<name.length();i++) {
    	
		char ch= name.charAt(i);
		
		if(Character.isDigit(ch)) {
		    count++;
			
		}
	 }
     System.out.println(count);
		
   
   }
 

}
