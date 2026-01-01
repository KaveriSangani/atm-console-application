package com.oops.polymorphism;

class Vehical {
	void fuelType() {
		System.out.println("fueltype");
	}
}
class Car extends Vehical{
	@Override
	void fuelType() {
		System.out.println("Petrol or Diesel");
	}
}
class ElectricCar extends Vehical{
	@Override
	void fuelType() {
		System.out.println("Battery Power");
	}
}
public class VehicalMain{
	public static void main(String args[]) {
		Vehical v1=new ElectricCar();
		Vehical v2=new Car();
		v1.fuelType();
		v2.fuelType();
		
	}
}