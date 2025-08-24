package org.people;

public class Person {
	
	public Person(int id) {
	this("Alpha");
	System.out.println("Person id" +id);
		
	}
	public Person(String name) {
		this(9997655667l);
		System.out.println("Person name"+name);
	}
	public Person(long phNo) {
		this(12334.232343);
		System.out.println("Phone no is"+phNo);
	}
	public Person(double geoloc ) {
		this(23,"chennai");
		System.out.println("Location"+geoloc);
	}
	public Person(int num, String add) {
		this("August",1);
		System.out.println("Address is"+num+"," +add);
	}
	public Person(String month, int date) {
		this(170, 55.5f);
		System.out.println("DOB is"+month+"/"+date);
	}
	public Person(int height, float weight) {
		this("Bachelor", 'B');
		System.out.println("Height in cm is"+height+",weight"+weight);
		}
	public Person(String edu, char degree) {
		this("TNAB", 2344.5566);
		System.out.println("Education qualification"+edu +","+degree);
	}
	public Person(String vehical, double number) {
		System.out.println("Vehical number"+vehical+number);
	}
}
