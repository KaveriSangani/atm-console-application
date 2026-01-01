package com.practiceinheritance;

public class CatSound extends AnimalSound{
	void sound() {
		System.out.println("Meows");
	}
	public static void main(String args[]) {
		AnimalSound a1=new CatSound();
		a1.sound();
	}

}
