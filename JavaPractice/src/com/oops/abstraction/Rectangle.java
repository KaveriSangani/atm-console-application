package com.oops.abstraction;

public class Rectangle extends Shape{
	int r=7;
	@Override
	public void area() {
		double a=3.14*r*r;
		System.out.println(a);
	}
	public static void main(String args[]) {
		Shape s=new Rectangle();
		s.area();
	}

}
