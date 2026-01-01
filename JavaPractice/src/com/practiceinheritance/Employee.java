package com.practiceinheritance;

public class Employee {
	String name;
	double salary;
	Employee(String name,double salary){
		this.name=name;
		this.salary=salary;
	}
	double calculateBonus() {
		return 0;
	}
	void displayDetails() {
		System.out.println("name of the employee :"+name);
		System.out.println("employee salary :"+salary);
	}
}
