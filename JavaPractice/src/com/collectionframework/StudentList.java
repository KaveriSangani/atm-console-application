package com.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class StudentList {

	public static void main(String[] args) {
		Student std1=new Student(1,"valli",21,500000.00);
		Student std2=new Student(2,"ishi",22,550000.00);
		Student std3=new Student(3,"pavi",21,600000.00);
		Student std4=new Student(4,"manju",19,900000.00);
		Student std5=new Student(5,"shanti",21,600000.00);
		
		List<Student> stdlist =new ArrayList<>();
		stdlist.add(std1);
		stdlist.add(std2);
		stdlist.add(std3);
		stdlist.add(std4);
		stdlist.add(std5);
		
		for(Student std:stdlist) {
			System.out.println(std);
		}
		
	}

}
