package my.Practice;

import java.util.Scanner;

public class MovieTheatre {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String show=sc.nextLine();
		int amo=0;
		switch(show) {
			case "Morning show"->amo=100;
			case "Matinee Show"->amo=150;
			case "Evening Show"->amo=200;
			default -> System.out.println("invalid credentials");
		}
		System.out.println("enter the age");
		int age=sc.nextInt();
		if(age<12) {
			double ticketPrice=0.5*amo;
			ticketPrice=amo-ticketPrice;
			System.out.println("enter show type :"+show);
			System.out.println("enter original price :"+amo);
			System.out.println(ticketPrice);
		}
		else {
			System.out.println("enter show type :"+show);
			System.out.println("enter original price :"+amo);
			System.out.println("no discount");
			System.out.println("final price :"+amo);

		}
	}

}
