package com.practiceConstructors;

class Person{
	String name;
	Address1 address;
	String phoneNo;
	Student student;
	public Person(String name,Address1 address,String phoneno,Student student) {
		this.name=name;
		this.address=address;
		this.phoneNo=phoneno;
		this.student=student;
	}
	public Person(Person person) {
		this.name=person.name;
		this.phoneNo=person.phoneNo;
		this.address=new Address1(person.address); 
		this.student=new Student(person.student);
	}
}
class Student{

	String branch;
	int rollno;
	public Student(String branch,int rollno) {
		this.branch=branch;
		this.rollno=rollno;
	}
	public Student(Student student) {
		this.branch=student.branch;
		this.rollno=student.rollno;
	}
}
class Address1{
	String city;
	public Address1(String city) {
		this.city=city;
	}
	public Address1(Address1 add) {
		this.city= add.city;
	}
}
public class StudentInfo {
	public static void main(String args[]) {
		Address1 add=new Address1("hyderabad");
		Student std=new Student("cse",101);
		Person p=new Person("ivanshi",add,"6301873476",std);
	}
}
