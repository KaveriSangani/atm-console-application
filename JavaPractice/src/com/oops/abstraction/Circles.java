package com.oops.abstraction;

public class Circles extends Shape{
	int l=20;
	int w=25;
	public static void main(String[] args) {
		Shape s=new Circles();
		s.area();
	}
	@Override
	public void area() {
		double a=l*w;
		System.out.println(a);	
	}
}
