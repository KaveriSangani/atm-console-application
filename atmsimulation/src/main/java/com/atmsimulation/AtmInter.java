package com.atmsimulation;

public interface AtmInter {
	double checkBalance();
	double deposit(double amount);
	double withdraw(double amount);
	void changePin(int newpin);
	}
