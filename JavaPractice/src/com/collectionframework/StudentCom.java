package com.collectionframework;

public class StudentCom{

	int sid;
	String sname;
	double marks;
	int age;

	public StudentCom(int sid,String sname,double marks,int age) {
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
		this.age=age;
		
	}

	@Override
	public String toString() {
		return "StudentCom [sid=" + sid + ", sname=" + sname + ", marks=" + marks + ", age=" + age + "]";
	}

}
