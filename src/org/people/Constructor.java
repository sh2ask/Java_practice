package org.people;

public class Constructor {
	public Constructor() {
		this("JAVA");
		System.out.println("Defaut");
	}
	public Constructor(int id) {
		this(34567.25252f);
		System.out.println(id);
	}
	public Constructor(String name) {
		this(12);
		System.out.println(name);
	}
	public Constructor(float sal) {
		System.out.println(sal);
	}
	public static void main(String[] args) {
		Constructor c = new Constructor();
	}

}
