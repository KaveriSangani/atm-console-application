package com.practiceinheritance;

public class Dell {
	static int dell=4;
//	private Building(){
//		
//	}
	static void show() {
		System.out.println("show in parent ");
	}
	public static void main(String[] args) {
		System.out.println("main method ");
	}
}
class Laptop extends Dell{
	int hp=6;
	static int total;
	Laptop(){
		super();
		total=hp+dell;
	}
	
	static void display() {
		System.out.println(total);
	}
	public static void main(String Args[]) {
		System.out.println("main method ");
		Laptop l=new Laptop();
		l.display();
		show();
	}
}
