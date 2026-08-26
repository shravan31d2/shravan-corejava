package com.fundamentals;

public class IsPalindrome {

	public static void main(String[] args) {
		String name="madam";
		String name1="shravan";
		String reverse="";
		for(int i=name.length()-1;i>=0;i--) {
			reverse=reverse+name.charAt(i);
		}if(name.equals(reverse)) {
			System.out.println("ispolindrome");
		}else {
			System.out.println("not polindrome");
		}
	

  }

}
