package com.practiceinheritance;

public class Manager extends Employee{
	Manager(String name,double salary){
		super(name,salary);
	}
	@Override
	double calculateBonus() {
		return salary*0.3;
		
	}
	@Override
	void displayDetails() {
		displayDetails();
		System.out.println("employee salary :"+salary);
	}
	

}
