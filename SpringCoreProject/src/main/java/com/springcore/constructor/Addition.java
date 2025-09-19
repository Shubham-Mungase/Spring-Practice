package com.springcore.constructor;

public class Addition {
	private int a, b;

	public Addition(int a, int b) {
		super();
		this.a = a;
		this.b = b;
		System.out.println("int");
	}

	public Addition(double a, double b) {
		super();
		this.a = (int) a;
		this.b = (int) b;
		System.out.println("double");
	}
	public Addition(String a, String b) {
		super();
		this.a = Integer.parseInt(a);
		this.b = Integer.parseInt(b);
		System.out.println("String");
	}

	@Override
	public String toString() {
		return "Addition [a=" + a + ", b=" + b + "]";
	}
	
	
}
