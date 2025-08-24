package com.springcore.lifecycle;

public class Samosa {
	private double price;

	public Samosa() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Samosa(double price) {
		super();
		System.out.println("Setting Samosa Price throug Constructor");
		this.price = price;
	}

	@Override
	public String toString() {
		return "Samosa [price=" + price + "]";
	}
	
	// we can give any name in place of init, just need to update same in config xml
	public void init() {
		System.out.println("Samosa Bean initialized");
	}
	// we can give any name in place of destroy, just need to update same in config xml
	public void destroy() {
		System.out.println("Samosa Bean Destroyed");
	}
}
