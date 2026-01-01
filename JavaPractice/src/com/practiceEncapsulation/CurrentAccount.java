package com.practiceEncapsulation;

public class CurrentAccount extends Account{
	CurrentAccount(int accountNumber,String accountHolder,double balance){
		super(accountNumber,accountHolder,balance);
	}
	double overDraftLimit;
	void dispalyOverDraft() {
		System.out.println(overDraftLimit);
		
	}
	public static void main(String[] args) {
		SavingsAccount sa=new SavingsAccount(7624537,"Valli",200000.00);
		CurrentAccount ca=new CurrentAccount(7858759,"ivanshi",300000.00);
		sa.displayAccountDetails();
		ca.displayAccountDetails();
	}

}
