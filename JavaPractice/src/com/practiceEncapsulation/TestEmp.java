package com.practiceEncapsulation;

public class TestEmp {

	public static void main(String[] args) {
		EmployeeInfo e1=new EmployeeInfo();
		e1.setDetails("valli", 2000000.00, "SoftWare");
		EmployeeInfo e2=new EmployeeInfo();
		e2.setDetails("ivanshi", 100000.00, "frontend");
		EmployeeInfo e3=new EmployeeInfo();
		e3.setDetails("nani", 300000.00, "backendDev");
		e1.displayDetails();
		System.out.println("******************");
		e2.displayDetails();
		System.out.println("******************");
		e3.displayDetails();
	}

}
