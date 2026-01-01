package com.practiceEncapsulation;

public abstract class Loan{
	private int loanId;
	private String borrowerName;
	private double amount;
	
	public void setLoanId(int loanId) {
		this.loanId=loanId;
	}
	public int getLoanId() {
		return loanId;
	}
	
	public void setBorrowerName(String borrowerName) {
		this.borrowerName=borrowerName;
	}
	public String getBorrowerName() {
		return borrowerName;
	}
	
	public void setAmount(double amount) {
		this.amount=amount;
	}
	public double getAmount() {
		return amount;
	}
	abstract double calculateEMI();
	
	void showLoanDetails() {
		System.out.println("Loan Id :"+loanId);
		System.out.println("Borrower Name :"+borrowerName);
		System.out.println("amount : "+amount);
	}
}
