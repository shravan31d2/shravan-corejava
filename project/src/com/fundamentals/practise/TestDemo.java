package com.fundamentals.practise;

public class TestDemo {

	public static void main(String[] args) {
		Circle c=new Circle();
		c.area();
		
		Rectangle r=new Rectangle();
		r.area();

	}

}

class Shape{
	void area() {
		System.out.println("area method");
	}
}

class Circle extends Shape{
	double radius=5;
	
	@Override
	void area(){
		double result=3.14*radius*radius;
		System.out.println("Area of circle :"+result);
	}
}
class Rectangle extends Shape{
	double length=4;
	double breadth=7;
	
	@Override
	void area() {
		double result=length*breadth;
		System.out.println("area of rectangle :"+result);
	}
}
