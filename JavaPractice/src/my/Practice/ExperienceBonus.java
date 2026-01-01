package my.Practice;

import java.util.Scanner;

public class ExperienceBonus {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a=5;int b=10;
		System.out.println((a>b)?a+1:b+1);
		System.out.println("a= "+a+",b= "+b);
		
		boolean flag=false;
		String status=flag?"on":flag==false?"off":"unknown";
		System.out.println(status);
		
		int i=5;int j=5;
		int result=(a++ >b)?++a:--b;
		System.out.println("i= "+i+",j= "+j+",result= "+result);
		
		System.out.println("enter name of the employee..");
		String name=sc.nextLine();
		System.out.println("enter your experience..");
		int y=sc.nextInt();
		System.out.println("name of the employee is "+name);
		System.out.println("the years of experience is "+y);
		if(y<0) {
			System.err.println("Invalid experience entered. ");
		}else if(y>=10){
			System.out.println("your sal is 20000 incremented..");
		}
		else if(y>=5 || y>=9) {
			System.out.println("your salary is 10000 incremented..");
		}else if(y>=2 || y>=4) {
			System.out.println("your sal is 5000 incremented..");
		}else {
			System.out.println("your sal is not incremented..");
		}
		
		
	}

}
