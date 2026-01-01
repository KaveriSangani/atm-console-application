package com.practiceEncapsulation;

public class BankAccount {
	private long accNumber;
	private double balance;
	BankAccount(long accNumber,double balance){
		this.accNumber=accNumber;
		this.balance=balance;
	}
	public void setDeposit(double amount) {
		if(amount>0) {
			this.balance +=amount;
			System.out.println("Deposited "+amount);
		}
		else {
			System.out.println("deposited amount must be positive");
		}
	}
		
	public void setWithdraw(double amount) {
		if(amount>0 && balance>=amount) {
			this.balance -=amount;
			System.out.println("withdraw: "+amount);
		}
		else {
			System.out.println("you don't have enough money..");
		}
	}
	public double getBalance() {
		return balance;
	}
	void show() {
		System.out.println("acc num: "+accNumber);
		System.out.println("balance: "+balance);
	}
	
}
