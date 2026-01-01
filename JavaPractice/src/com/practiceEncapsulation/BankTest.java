package com.practiceEncapsulation;

import java.util.Scanner;
class InsufficientFundsException extends Exception{
	InsufficientFundsException(String msg){
		super(msg);
	}
}

class Bank {

	private double balance;
	
	Bank(double balance){
		this.balance=balance;
	}	
	public void deposit(double amount) {
		balance +=amount;
		System.out.println("deposite: "+ amount+" currentBalance: "+balance);
	}
	public void withdraw(double amount) throws InsufficientFundsException {
		if(amount>balance) {
			throw new InsufficientFundsException("Insufficient Balance");
		}
		else {
			balance -=amount;
			System.out.println("withdraw: "+amount+" currentBalance: "+balance);
		}
	}
}

public class BankTest{
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
//		double amount=sc.nextDouble();	
		Bank b=new Bank(1000);
		b.deposit(1200); 
        try {
            b.withdraw(3000); 
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
	}
}
