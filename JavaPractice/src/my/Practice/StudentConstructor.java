package my.Practice;
import java.util.Scanner;
public class StudentConstructor {
	String name;
	int age;
	StudentConstructor(){
		this(21);
		System.out.println("No argument constructor called");
	}
	StudentConstructor(String name,int age)
	{  
		this.name=name;
		this.age=age;
		System.out.println("double arg constructor called");	
	}
	StudentConstructor(int age){
		this("valli",age);
		System.out.println("single argument constructor called");
	}
	public static void main(String args[]) {
		StudentConstructor c1=new StudentConstructor();
		c1.display();
	}
	void display() {
		System.out.println("Student name : "+name);
		System.out.println("Student age : "+age);
		
	}

}
