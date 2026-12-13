package com.oops.Abstraction;

public class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("dog sounds like bow-bow");
	}

	@Override
	public void eat() {
		System.out.println("dog mostly eat non-veg");
	}

	
	@Override
	public void walk() {
		System.out.println("dog can walk like anything ");
	}

	
		

	

}
