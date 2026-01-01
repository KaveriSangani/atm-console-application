package com.practiceEncapsulation;

public class Student {
	public static void main(String args[]) {
		StudentDetails s=new StudentDetails();
		s.setStuName("valli");
		String StuName=s.getName();
		System.out.println(StuName);
		s.setStuId(101);
		System.out.println("student id :"+s.getStuId());
		s.setMarks(98);
		System.out.println("marks :"+s.getMarks());
		s.setAge(22);
		System.out.println("stu age"+s.getAge());
	}
}
