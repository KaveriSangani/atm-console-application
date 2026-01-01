package com.stringhandling;

class Student{
	public  String toString() {
		return "valli";
		
	}
}
public class ToStringMethod {

	public static void main(String[] args) {
		Student s=new Student();
		System.out.println(s); //if we not given any return type to student class then gives addess 
//		of that student but overriding the object string class but if we given any return type it prints it.

		String s2=new String("kaveri");
		System.out.println(s2); //its not calling the to string of the object class but s2 is calling the to string of string class
	}

}
