package com.practiceEncapsulation;

public class Account{
	private int accountNumber;
	private String accountHolder;
	private double balance;
	
	Account(int accountNumber,String accountHolder,double balance){
		this.accountNumber=accountNumber;
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber=accountNumber;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void SetAccountHolder(String accountHolder) {
		this.accountHolder=accountHolder;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public double getBalance() {
		return balance;
	}
	void displayAccountDetails(){
		System.out.println(accountNumber);
		System.out.println(accountHolder);
		System.out.println(balance);
	}
	

}
