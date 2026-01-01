package com.practiceEncapsulation;
import java.util.Scanner;

public class BankLoans {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("HomeLoan details...");
		HomeLoan hl=new HomeLoan();
		hl.calculateEMI();
		System.out.println("enter the payment...");
		hl.makePayment(sc.nextDouble());
		hl.rewardPoints(40000);
		System.out.println("the loan id is :");
		hl.setLoanId(sc.nextInt());
		System.out.println("the borrower name is:");
		hl.setBorrowerName(sc.next());
		System.out.println("enter the amount");
		hl.setAmount(sc.nextDouble());
		hl.showLoanDetails();
		
		
		System.out.println();
		System.out.println("Car Loan details...");
		CarLoan cl=new CarLoan();
		cl.calculateEMI();
		System.out.println("enter the payment...");
		cl.makePayment(sc.nextDouble());
		cl.rewardPoints(30000);
		System.out.println("the loan id is :");
		cl.setLoanId(sc.nextInt());
		System.out.println("the borrower name is:");
		cl.setBorrowerName(sc.next());
		System.out.println("enter the amount");
		cl.setAmount(sc.nextDouble());
		cl.showLoanDetails();
		
		
		System.out.println();
		System.out.println("Personal Loan...");
		PersonalLoan pl=new PersonalLoan();
		pl.calculateEMI();
		System.out.println("enter the payment...");
		pl.makePayment(sc.nextDouble());
		pl.rewardPoints(39000);
		System.out.println("the loan id is :");
		pl.setLoanId(sc.nextInt());
		System.out.println("the borrower name is:");
		pl.setBorrowerName(sc.next());
		System.out.println("enter the amount");
		pl.setAmount(sc.nextDouble());
		pl.showLoanDetails();
	}

}
