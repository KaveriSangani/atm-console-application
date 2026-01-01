package com.PracticeChatgpt;

import java.util.Scanner;

public class DaysCalculation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		String day=sc.next().toLowerCase();
		String[] allDays= {"monday","tuesday","wednesday","thursday","friday","saturday","sunday"};
		int currentDay=0;
		System.out.println(allDays[0]);
		for(int i=0;i<allDays.length;i++) {
			if(allDays[i].equals(day)) {
				currentDay=i;
				break;
			}
		}
		System.out.println(currentDay);
		if(currentDay==-1) {
			System.out.println("you entered a wrong entry");
		}
		int rem=(currentDay+num)%7;
		System.out.println(allDays[rem]);
	}

}
