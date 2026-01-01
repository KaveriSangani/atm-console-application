package com.atmsimulation;


public class AtmOperations implements AtmInter {
	
	ATMSimulation atm;
	AtmOperations(ATMSimulation atm){
		this.atm=atm;
	}

	@Override
	public double checkBalance() {
		return atm.getCheckBalance();
	}

	@Override
	public double deposit(double amount) {
		if(amount<=0) {
			System.out.println("invalid amount");
			return atm.getCheckBalance();
		}
		else {
			double total=atm.getCheckBalance()+amount;
			atm.setCheckBalance(total);
			return total;
		}
		
	}

	@Override
	public double withdraw(double amount) {
	    if (amount <= 0) {
	        System.out.println("Invalid amount");
	        return atm.getCheckBalance();
	    } 
	    else if (amount > atm.getCheckBalance()) {
	        System.out.println("Insufficient balance");
	        return atm.getCheckBalance();
	    } 
	    else {
	        double total = atm.getCheckBalance() - amount;
	        atm.setCheckBalance(total);
	        System.out.println("Withdraw successful");
	        return total;
	    }
	}

	@Override
	public void changePin(int newpin) {
		
		atm.setPin(newpin);
		System.out.println("your pin successfully changed");
	}

	

}
