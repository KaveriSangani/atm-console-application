package com.javaproject;

public class StudentResult implements ResultCalculator{

	@Override
	public void calculateResult(Student student) {
		int[] marks=student.getMarks();
		int total=0;
		for(int m:marks) {
			total +=m;
		}
		double percentage=(total/500.0)*100;
		String grade;
		
		if(percentage>=90) grade ="A+";
		else if(percentage>=80) grade="A";
		else if(percentage>=70) grade="B";
		else if(percentage>=60) grade="C";
		else if(percentage>=50) grade="D";
		else if(percentage>=40) grade="E";
		else grade="FAIL";	
		
		System.out.println("=================RESULT CARD==============");
		System.out.println("Name           :"+student.getName());
		System.out.println("Roll Number    :"+student.getRollNumber());
		System.out.println("Total Marks    :"+total);
		System.out.println("Percentage     :"+percentage+"%");
		System.out.println("Grade          :"+grade);
	}
}
