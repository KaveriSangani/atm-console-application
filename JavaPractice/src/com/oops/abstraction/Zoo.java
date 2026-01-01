package com.oops.abstraction;

public class Zoo{

	public static void main(String[] args) {
		System.out.println("Dog info....");
		Animal ad=new Dog();
		ad.sound();
		ad.eat();
		ad.sleep();
		System.out.println("Cat info....");
		Animal ac=new Cat();
		ac.sound();
		ac.eat();
		ac.sleep();
		System.out.println("Monkey info....");
		Animal am=new Monkey();
		am.sound();
		am.eat();
		am.sleep();
	}

}
