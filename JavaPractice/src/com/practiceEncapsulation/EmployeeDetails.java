package com.practiceEncapsulation;

import java.util.Scanner;

public class EmployeeDetails {
	
	
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);	

	Employee emp=new Employee(sc.next(),sc.nextInt());
	emp.setEid(sc.nextInt());
	System.out.println(emp.getEid());
	sc.nextLine();
	emp.setEmpName(sc.nextLine());
//	System.out.println(emp.getEmpName());
	emp.setAge(sc.nextInt());
	System.out.println(emp.getAge());
	emp.setSalary(sc.nextDouble());
	System.out.println(emp.getSalary());
	emp.setEmail(sc.next());
	System.out.println(emp.getEmail());
	
	}

}
