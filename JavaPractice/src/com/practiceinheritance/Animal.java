package com.practiceinheritance;

public class Animal {
	String name;
	String type;
	Animal(String name,String type){
		this.name=name;
		this.type=type;
	}
	void showAnimalDetails() {
		System.out.println("name of the animal :"+name);
		System.out.println("type of the animal :"+type);
	}
	
}
