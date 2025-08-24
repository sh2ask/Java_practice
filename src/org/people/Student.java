package org.people;

public class Student extends Person{
	public Student() {
		this(232);
		System.out.println("child Default");
		}
	public Student(int id) {
		this("Beta");
		System.out.println("Student id"+id);
	}
	public Student(String name) {
		this(12, "August");
		System.out.println("Student name"+name);
	}
	public Student(int date, String month) {
		this(123213213l);
		System.out.println("Student dob"+date+"/"+month);
	}
	public Student(long phNo) {
		this(123.232);
		System.out.println("Student phone number"+phNo);
	}
	public Student(double geoloc) {
		this(12, "Chennai", 6002);
		System.out.println("goelocation is"+geoloc);
	}
	public Student(int num,String add, int pin) {
		this("ABC", 434554l);
		System.out.println("Address is"+num+add+","+pin);
	}
	public Student(String colname, long colid) {
		this("comp", 2025);
		System.out.println("College name and id"+colname+","+colid);
	}
	public Student(String dept, int year) {
		this(2025, 2142l);
		System.out.println("Student dept and year"+dept+"&"+year);
	}
	public Student(int startyr, long fees) {
		super(2345);
		System.out.println("Commencment yr and fees"+startyr+"&"+fees);
	}
	public static void main(String[] args) {
		Student s = new Student();
	}
}