package com.practiceEncapsulation;

public class HomeLoan extends Loan implements Payable{
	private double homeValue;
	@Override
	double calculateEMI() {
		return getAmount() * 0.06/12;
	}
	
	@Override
	public void makePayment(double amount) {
		System.out.println("home loan payment of rupees "+amount+" received successfully");
	}
}
