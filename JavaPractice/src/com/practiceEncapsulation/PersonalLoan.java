package com.practiceEncapsulation;

public class PersonalLoan extends Loan implements Payable{
	private boolean isLatePayment;
	double calculateEMI(){
		return getAmount() * 0.10/12;
	}
	public void makePayment(double amount) {
		if(isLatePayment) {
			System.out.println("late payment! a penality of 500 rupees");
			amount+=500;
		}
		System.out.println("personal loan payment of rupees :"+amount+" processed");
		
	}
}
