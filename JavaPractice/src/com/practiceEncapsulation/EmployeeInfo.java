package com.practiceEncapsulation;

public class EmployeeInfo {
	private String name;
	private double salary;
	private String designation;
	
	void setDetails(String name,double salary,String designation){
		this.name=name;
		this.salary=salary;
		this.designation=designation;
	}
	void displayDetails() {
		System.out.println("name of the employee: "+name);
		System.out.println("Salary of the employee: "+salary);
		System.out.println("designation of the employee: "+designation);
	}
}
