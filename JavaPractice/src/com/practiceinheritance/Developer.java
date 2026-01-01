package com.practiceinheritance;

public class Developer extends Employee {
	Developer(String name,double salary){
		super(name,salary);
	}

	@Override
	double calculateBonus() {
		return salary*0.5;
		
	}
	@Override
	void displayDetails() {
		displayDetails();
		System.out.println("employee salary :"+salary);
	}
	
}
