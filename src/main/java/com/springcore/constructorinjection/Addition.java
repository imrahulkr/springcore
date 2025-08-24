package com.springcore.constructorinjection;

public class Addition {
	private int a;
	private int b;
	public Addition() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Addition(int a, int b) {
		super();
		this.a = a;
		this.b = b;
		System.out.println("Inside int constructor");
	}
	public Addition(double a, double b) {
		super();
		this.a = (int)a;
		this.b = (int)b;
		System.out.println("Inside double constructor");
	}
	public void doSum() {
		System.out.println("sum is : " + (this.a + this.b));
	}
	
}
