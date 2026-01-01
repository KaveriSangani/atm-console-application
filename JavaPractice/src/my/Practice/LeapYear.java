package my.Practice;

import java.util.Scanner;

public class LeapYear {
	static boolean isLeapYear(int year) {
		boolean status=false;
		if( year%100 !=0 ||(year%400==0)) {
			if(year%4==0) {
				status=true;
			}
		}
		return status;
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int year=sc.nextInt();
	boolean leap=isLeapYear(year);
	if(leap) {
		System.out.println(year+" is leap year");
	}
	else {
		System.out.println(year+" is not leap");
	}
	}

}
