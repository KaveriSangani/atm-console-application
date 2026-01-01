package com.practiceinheritance;

public class DogSound extends AnimalSound {
	void sound() {
		System.out.println("Barks");
	}
	public static void main(String args[]) {
		AnimalSound a2=new DogSound();
		a2.sound();
	}
}
