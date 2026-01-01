package com.practiceConstructors;

import java.util.Scanner;

class Employee {
	
	String name;
	String job;
	int age;
	Address address;
	
	
	public Employee(String name,String job,int age,Address address) {
		this.name=name;
		this.job=job;
		this.age=age;
		this.address=address;
	}
	public Employee(Employee emp) {
		this.name=emp.name;
		this.job=emp.job;
		this.age=emp.age;
		this.address =new Address(emp.address);
	}
}
	class Address{
		int flatno;
		String city;
		String district;
		public Address(int flatno,String city,String district) {
			this.flatno=flatno;
			this.city=city;
			this.district=district;
		}
		public Address(Address add) {
			this.flatno=add.flatno;
			this.city=add.city;
			this.district=add.district;
		}
	}
	public class EmployeeDetail{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			Address add=new Address(121,"Akividu","West Godavari");
			Employee emp=new Employee("valli","manager",23,add);
			System.out.println(emp.name);
			System.out.println(emp.job);
			System.out.println(emp.age);
			System.out.println(emp.address.flatno);
			System.out.println(emp.address.city);
			System.out.println(emp.address.district);
			Employee emp1=new Employee(emp);
			System.out.println(emp1.name);
			System.out.println(emp1.job);
			System.out.println(emp1.age);
			System.out.println(emp1.address.flatno);
			emp1.address.city="bhimavaram";
			System.out.println(emp1.address.city);

			}
}


