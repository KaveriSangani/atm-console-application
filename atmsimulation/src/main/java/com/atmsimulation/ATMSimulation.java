package com.atmsimulation;

public class ATMSimulation {

	private String accHolderName;
	private long accNumber;
	private int pin;
	private double checkBalance;
	
	ATMSimulation(String accHolderName,long accNumber,int pin,double checkBalance){
		this.accHolderName=accHolderName;
		this.accNumber=accNumber;
		this.pin=pin;
		this.checkBalance=checkBalance;
	}
	
	public String getAccHolderName() {
		return accHolderName;
	}
	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}
	public long getAccNumber() {
		return accNumber;
	}
	public void setAccNumber(long accNumber) {
		this.accNumber = accNumber;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public double getCheckBalance() {
		return checkBalance;
	}
	public void setCheckBalance(double checkBalance) {
		this.checkBalance = checkBalance;
	}
	
	

}
