package com.practiceEncapsulation;

public interface Payable{
	void makePayment(double amount);
	default void rewardPoints(double paymentAmount) {
		if(paymentAmount>50000) {
			System.out.println("you earned bonus reward points for high-value payment!");
		}
		else {
			System.out.println("you earned regular reward points for timely payment! ");
		}
	}
}
