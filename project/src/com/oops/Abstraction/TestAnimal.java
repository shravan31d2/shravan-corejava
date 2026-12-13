package com.oops.Abstraction;

public class TestAnimal {

	public static void main(String[] args) {
		
		//up-casting is the converting a child class object reference into a parent class reference
		Animal c = new Cat();
		c.sound();
		c.eat();
		c.walk();
		
		
		Animal d = new Dog();
		d.sound();
		d.eat();
		d.walk();
		d.sleep();
		
		
		
	}

}
