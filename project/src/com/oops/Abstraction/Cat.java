package com.oops.Abstraction;

public class Cat implements Animal{
	
	@Override
	public void sound() {
		System.out.println("cat can sounds like meow meow");
	}
	
	@Override
	public void eat() {
		System.out.println("cat can eat rats");
	}
	
	@Override
	public void walk() {
		System.out.println("cat can walk like cat-walk");
	}
	
}
