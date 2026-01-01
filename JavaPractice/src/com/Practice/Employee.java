package com.Practice;
import java.util.Scanner;
public class Employee {
	{ 
	 Scanner sc=new Scanner(System.in);
//	 int n=sc.nextInt();
	 
	 String EName=sc.next();
	 int salary=sc.nextInt();
	 System.out.println("Name of the Employee "+EName);
	 System.out.println("Salary "+salary);
	 double annualSalary=salary*12;
	 double annualbonus=(annualSalary*10)/100;
	 System.out.println(annualSalary);
	 System.out.println(annualbonus);
	 double total=annualSalary+annualbonus;
	 System.out.println(total);
	 
	}
	 
//	 static String EmpName="Valli";
//	 static int salary=5000; 
//	 
//	{
//		 System.out.println("Name of the Employee "+EmpName);
//		 System.out.println("Salary "+salary);
//		 double annualSalary=salary*12;
//		 double annualbonus=(annualSalary*10)/100;
//		 System.out.println(annualSalary);
//		 System.out.println(annualbonus);
//	}
//	 

	
	public static void main(String[] args) {
		Employee s=new Employee();
	}

}