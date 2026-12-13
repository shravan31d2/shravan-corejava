package com.Encapsulation;
//if not having main method in our class we can consider as DTO:-Data Transfer Object
public class Employee {
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	private int id;
	private String name;
	private double sal;

}
