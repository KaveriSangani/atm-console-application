package com.practiceEncapsulation;

public class StudentDetails {
	private String stuName;
	private int stuId;
	protected int marks;
	private int age;	
	
	public void setStuName(String stuName) {
		this.stuName=stuName;
	}
	String getName() {
		return stuName;
	}
	
	void setStuId(int stuId) {
		this.stuId=stuId;
	}
	int getStuId() {
		return stuId;
	}

	void setMarks(int marks) {
		this.marks=marks;
	}
	int getMarks() {
		return marks;
	}
	
	void setAge(int age) {
		this.age=age;
	}
	int getAge() {
		return age;
	}
	
}
