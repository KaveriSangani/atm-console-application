package com.Practice;

public class CircleOperations {
	int r;
	CircleOperations(int radius){
		this.r=radius;
		}
	static double getArea(int radius) {
		return Math.PI*radius*radius;
	}
	void displayCircleDetails() {
		System.out.println("radius of the circle is"+ r);
		double area=getArea(r);
		System.out.println("Area"+area);
	}
	public static void main(String args[]) {
		CircleOperations c1=new CircleOperations(10);
		c1.displayCircleDetails();
	}
	

	
	
	
	
	
	
	
	
	
	
	
}
