package com.collectionframework;

public class Student {
	int stuId;
	String stuName;
	int stuAge;
	double stuSalary;
	
	public Student(int stuId,String stuName,int stuAge,double stuSalary) {
		super();
		this.stuId=stuId;
		this.stuName=stuName;
		this.stuAge=stuAge;
		this.stuSalary=stuSalary;
		
	}

	@Override
	public String toString() {
		return "Student [stuId=" + stuId + ", stuName=" + stuName + ", stuAge=" + stuAge + ", stuSalary=" + stuSalary
				+ "]";
	}
	
}
