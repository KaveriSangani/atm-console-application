package com.practiceinheritance;

public class Intern extends Employee{
	Intern(String name,double salary){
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
