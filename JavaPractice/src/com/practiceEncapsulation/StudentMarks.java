package com.practiceEncapsulation;

import java.util.Scanner;

public class StudentMarks {
	Scanner sc=new Scanner(System.in);
	String name=sc.nextLine();
	int rollNo=sc.nextInt();
	int marks=sc.nextInt();
	void display() {
		System.out.println("name "+name);
		System.out.println("rollNo "+rollNo);
		System.out.println("marks "+marks);
	}

	public static void main(String[] args) {
		StudentMarks s=new StudentMarks();
		s.display();
		
	}

}
