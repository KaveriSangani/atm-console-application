package com.practiceEncapsulation;

public class CarLoan extends Loan implements Payable{
	@Override
	double calculateEMI() {
		return getAmount() *0.08/12;
	}

	@Override
	public void makePayment(double amount) {
		System.out.println("Car loan payment of rupees "+amount+" received successfully");
		
	}
	
}
