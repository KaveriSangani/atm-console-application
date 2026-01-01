package my.Practice;

public class Bank {
	static int currentBalance=1000;
	public static void greetCustomer() {
		System.out.println("Hello, Welcome to the banking application");
	}
	public void deposit(int amount) {
		currentBalance+=amount;
		System.out.println("Amount deposit successfully and ur amount is "+currentBalance);
	}
	public static void withdrawal(int amount){
		currentBalance-=amount;
		System.out.println("Amount withdrawal successfully and ur amount is "+currentBalance);
	}
	public int getCurrentBalance() {
		return currentBalance;
	}
	public static void main(String args[]) {
		greetCustomer();
		Bank bank=new Bank();
		bank.deposit(5000);
		withdrawal(2000);
		System.out.println(bank.getCurrentBalance());
		
		
	}
}
