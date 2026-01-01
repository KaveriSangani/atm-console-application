package my.Practice;

import java.util.Scanner;

public class Restaurant {
    static void meal(int budget) {
    	if(budget<100) {
			System.out.println("Sorry not enough meal..");
    	}
		else if(100>=budget || 200>=budget) {
			System.out.println("Basic meal selected..");
		}
		else {
			System.out.println("Premium meal selected");
		}
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int Choice=sc.nextInt();
		System.out.println("Customer's budget...");
		int budget=sc.nextInt();
		switch(Choice) {
		case 1->{
			System.out.println("you have selected Breakfast");
			meal(budget);
		}
		case 2->{
			System.out.println("you have selected fot Lunch");
			meal(budget);
		}
		case 3->{
			System.out.println("you have selected for Dinner");
			meal(budget);
		}
		}

	}

}
