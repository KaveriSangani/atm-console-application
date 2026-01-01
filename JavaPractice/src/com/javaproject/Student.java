package com.javaproject;

public class Student {
	String studentName;
	int rollNo;
	int[] marks=new int[5];
	public Student(String studentName,int rollNo) {
		this.studentName=studentName;
		this.rollNo=rollNo;
	}
	public void setMarks(int[] marks) {
		this.marks=marks;
	}
	public int[] getMarks() {
		return marks;
	}
	public String getName() {
		return studentName;
	}
	public int getRollNumber() {
		return rollNo;
	}
	
	
}
