package com.practiceinheritance;
class Employees{
	
	String name;
	double salary;
	public Employees(String name2, double salary2) {
		this.name=name2;
		this.salary=salary2;
	}
}
public class Managerr extends Employees{
	double bonus=500;
	Managerr(String name,double salary){
		super(name,salary);
	}
	void totalSalary() {
		System.out.println("name "+name);
		System.out.println("salary "+ (salary+bonus));
	}
	public static void main(String[] args) {
		Managerr m=new Managerr("valli",400000);
		m.totalSalary();
	}

}
