package com.practiceConstructors;

public class Vehical {
	String brand;
	double price;
	String name;
	int id;
	
		Vehical(){
			System.out.println("no-arg constructor called from parent..");
		}
	Vehical(String brand,double price){
		System.out.println("two-arg constructor called from parent..");
		this.brand=brand;
		this.price=price;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started from parent..");
		

	}

}
class Bike extends Vehical{
	Bike(){
		super("1a",30000.00);
		System.out.println("no arg constructor called from child..");
	}
	
	Bike(String brand,double price){
		this();
		System.out.println("two-arg constructor called from child !");
//		this.brand=brand;
//		this.price=price;
	}
	public static void main(String args[]) {
		System.out.println("main method started from child..");
		Bike v=new Bike("1a",120000.00);
		System.out.println(v.brand);
		System.out.println(v.price);
//		Bike b=new Bike("z",100000.00);
		
	}                                                        
}
