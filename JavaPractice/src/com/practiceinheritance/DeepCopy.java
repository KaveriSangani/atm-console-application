package com.practiceinheritance;
class Students{
	String name;
	Address1 address1;
	public Students(String name,Address1 address1) {
		this.name=name;
		this.address1=address1;
	}
	public Students(Students students) {
		this.name=students.name;
		this.address1=new Address1(students.address1);
	}
}
class Address1{
	String city;
	public Address1(String city) {
		this.city=city;
	}
	public Address1(Address1 address1) {
		this.city=address1.city;
	}
}
public class DeepCopy {
	public static void main(String[] args) {   
		System.out.println("main method started..");
		Address1 address1=new Address1("hyderabad");
		Students std=new Students("valli",address1);
		System.out.println(std.name);
		System.out.println(std.address1.city);
		Students st2=new Students(std);
		System.out.println(st2.name);
		System.out.println(st2.address1.city);
		System.out.println("****************************");
		st2.address1.city="banglore";
		System.out.println(st2.name);
		System.out.println(st2.address1.city);
		System.out.println(std.name);
		System.out.println(std.address1.city);
	}
}


















