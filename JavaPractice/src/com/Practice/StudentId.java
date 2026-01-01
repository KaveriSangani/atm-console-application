package com.Practice;
import java.util.Scanner;
public class StudentId {
	int count=2;
	static int id=501;
	static int stuId=0;
	void student1(String name,int age,int marks) {
//		StudentId s=new StudentId();
		stuId=id++;
		System.out.println("StudentId :"+stuId);
		System.out.println("StudentName :"+name);
		System.out.println("StudentAge :"+age);
		System.out.println("StudentMarks :"+marks);
		
	}
	void student2(String name,int age,int marks) {
		stuId=id++;
		System.out.println("StudentId :"+stuId);
		System.out.println("StudentId :"+stuId);
		System.out.println("StudentName :"+name);
		System.out.println("StudentAge :"+age);
		System.out.println("StudentMarks :"+marks);
	}
	void student3(String name,int age,int marks) {
		stuId=id++;
		System.out.println("StudentId :"+stuId);
		System.out.println("StudentId :"+stuId);
		System.out.println("StudentName :"+name);
		System.out.println("StudentAge :"+age);
		System.out.println("StudentMarks :"+marks);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String SName=sc.next();
		int Age=sc.nextInt();
		int Marks=sc.nextInt();
		StudentId si=new StudentId();
		si.student1(SName,Age,Marks);
		si.student2(SName,Age,Marks);
		si.student3(SName,Age,Marks);
	}

}
