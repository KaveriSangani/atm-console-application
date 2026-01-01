package com.oops.polymorphism.copy;

public class PaymentProcesser {
	void main() {
		makePayment(6543673,3000);
		makePayment("icicbank@upi",5000);
		makePayment(900);
	}
	void makePayment(long cardNumber,double amount){
		double creditLimit=5000;
		if(amount<=5000) {
			System.out.println("your payment are processing");
			double balance=creditLimit-amount;
			double total_amo=balance+balance*0.02;
			System.out.println("final amount through creditCard:"+total_amo);
		}
		else {
			System.out.println("Insufficient credit Limit");
		}
	}
	void makePayment(String upiId,double balance) {
		double amount=500;
		if(upiId.contains("@upi")){
			double totalBalance=balance-amount;
			double Total=totalBalance+50;
			System.out.println("final amount through upiId :"+Total);
		}		
	}
	void makePayment(double amount) {
		double bal=1000;
		if(amount>bal) {
			double balance=amount-bal;
			System.out.println("final amount through makePayment :"+balance+100);
		}
		else {
			System.out.println("Payment received in cash...");
		}
	}
}
