package com.practiceEncapsulation;

public class SavingsAccount extends Account{
	double interestRate;
	SavingsAccount(int accountNumber,String accountHolder,double balance){
		super(accountNumber,accountHolder,balance);
	}
	
	void calculateInterest() {
		double bal=getBalance()*(interestRate/100);
		System.out.println(bal);
	}
}
