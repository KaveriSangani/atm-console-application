package com.practiceEncapsulation;

public class TestBankAcc {

	public static void main(String[] args) {

		BankAccount ba=new BankAccount(82648l,1000);
		ba.show();
		ba.setDeposit(2000);
		ba.setWithdraw(3000);
		ba.setWithdraw(3000);
		ba.show();
	

	}

}
