package com.oops.Abstraction;


//interface cannot have constructors
// by default interface is abstract whether we give or not
// interface tells what to do not how to do

public interface Animal {
	
	// by default interface methods are static and public
	public abstract void sound();
	
	// abstract methods do not specify a body
	// void sleep(){
//	
//}
	
	public abstract void eat ();
	
	
	public abstract void walk();
	
	//if you something you can change in interface ,errors shown in every implments classes
	//so to avoid this error occurance ,java introduces default method after java 8 version
	// for particular classes where you want to implements those methods to get an desirable output
	
	// this is method for provide back-ward compatability
	default void sleep() {	
		System.out.println("animals can sleep");
	}
	
	//public abstract void sound();
	// these are declaration
	// these are the design and plan to create classes
// these are the requirements they have given to us to implement
}
