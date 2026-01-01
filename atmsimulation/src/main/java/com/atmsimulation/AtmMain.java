package com.atmsimulation;

import java.util.Scanner;

public class AtmMain {
	static Scanner sc=new Scanner(System.in);	
	
	
	public static void main(String[] args) {
		ATMSimulation a1=new ATMSimulation("ishu",23456,2341,3000);
		ATMSimulation a2=new ATMSimulation("valli",846589,7854,12000);
		ATMSimulation a3=new ATMSimulation("pavi",86789,1231,5000);
		ATMSimulation a4=new ATMSimulation("manju",864398,2871,4000);
		ATMSimulation a5=new ATMSimulation("shanti",849759,3451,2000);
		
		ATMSimulation[] arr= {a1,a2,a3,a4,a5};
		ATMSimulation arr_user=null;
		
		System.out.println("Enter Your accNumber ");
		long accNum=sc.nextLong();
		System.out.println("Enter Your pin ");
		int pin=sc.nextInt();
		
		
		for(ATMSimulation atm:arr) {
			if(accNum==atm.getAccNumber() && pin==atm.getPin()) {
				arr_user=atm;
				break;
			}
		}
		if(arr_user!=null) {
			AtmOperations d=new AtmOperations(arr_user);
			 while(true) {
			        System.out.println("\n--- ATM MENU ---");
			        System.out.println("1. Withdraw");
			        System.out.println("2. Deposit");
			        System.out.println("3. Change PIN");
			        System.out.println("4. Check Balance");
			        System.out.println("5. Exit");
			        System.out.print("Enter choice: ");

			        int a = sc.nextInt();
			
			        switch(a) {
		            case 1:
		                System.out.print("Enter amount to withdraw: ");
		                double w = sc.nextDouble();
		                System.out.println("Balance: " + d.withdraw(w));
		                break;

		            case 2:
		                System.out.print("Enter amount to deposit: ");
		                double dep = sc.nextDouble();
		                System.out.println("Balance: " + d.deposit(dep));
		                break;

		            case 3:
		                System.out.print("Enter new PIN: ");
		                int newpin = sc.nextInt();
		                d.changePin(newpin);
		                break;

		            case 4:
		                System.out.println("Balance: " + d.checkBalance());
		                break;

		            case 5:
		                System.out.println("Thank you for using ATM");
		                System.exit(0);

		            default:
		                System.out.println("Invalid choice");
		        }
			 }
		}
		else {
			System.out.println("user not found!");
		}
		
	}

}
