package com.practiceinheritance;

class Vehical {
	String brand;
	private int speed;
//	private int s;
	
	
	
//	Vehical(int s){
//		this.s=s;
//	}
	
	Vehical(String brand,int speed){
		this.brand=brand;
		this.speed=speed;
	}
	void show() {
		System.out.println("Brand :"+brand);
		System.out.println("speed :"+speed);
	}
}

class Car extends Vehical{
	String fuelType;
		
//	Car(int s){
//		super(s);
//	}
	Car(String brand,int speed,String fuelType){
		super(brand,speed);
		this.fuelType=fuelType;
	}
	
	void display() {
		show();
		
		System.out.println("fuelType :"+fuelType);
	}
//	void display2() {
//		System.out.println(s);
//	}
}
public class MyVehical{
	public static void main(String[] args) {
	Car c=new Car("kia",180,"petrol");
	c.display();
//	Car c1=new Car(100);
//	c1.display2();
	}

}
