package com.practiceinheritance;

class Student implements Cloneable{
	String name;
	Address address;
	public Student(String name,Address address) {
		this.name=name;
		this.address=address;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
}
	class Address{
		String city;
		public Address(String city) {
			this.city=city;
		}
	
}

public class ShallowCopy {
	public static void main(String[] args) throws CloneNotSupportedException{
		System.out.println("main method started..");
		Address address=new Address("Hyderabad");
		Student s=new Student("laxmi",address);
		System.out.println(s.name);
		System.out.println(s.address.city);
		
		Student s2=(Student)s.clone();
		System.out.println(s2.name);
		System.out.println(s2.address.city);
		System.out.println("----------------------------");
		s2.name="satti babu";
		s2.address.city="Banglore";
		System.out.println(s2.name);
		System.out.println(s2.address.city);
		System.out.println(s.name);
		System.out.println(s.address.city);
		
		
		
	}

}
