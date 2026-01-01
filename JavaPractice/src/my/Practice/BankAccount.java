package my.Practice;
import java.util.Scanner;
public class BankAccount {
//	int getAmo=0;
	static Scanner sc=new Scanner(System.in);
	double balance=200;
	String usename="kaveri";
	 void withdrawAmount(double Deposite) {
		System.out.println("how much money ur withdraw");
		double withdraw=sc.nextDouble();
		double withdrawAmo=Deposite-withdraw;
		System.out.println(withdrawAmo);
		deposit(withdrawAmo);
	}
	 void deposit(double amount) {
		System.out.println("how much you deposit the amount");
		double dAmo=sc.nextDouble();
		double depositAmo=amount+dAmo;	
//		System.out.println(depositAmo);
//		currentBalance(depositAmo);
	}
	
	 void currentBalance() {
		System.out.println(usename+" your acount balance is : "+balance);	
	}
	 void  deposite(double amount) {
		 balance+=amount;
		 System.out.println(balance+ " amount is deposited ");
		 
	 }
	 void withdraw(double amount) {
		 balance-=amount;
		 System.out.println(balance+" amount is withdraw");
	 }
	public static void main(String[] args) {
		
      BankAccount b = new BankAccount();
		b.currentBalance();
		b.deposite(200);
		b.withdraw(300);
	}

}
