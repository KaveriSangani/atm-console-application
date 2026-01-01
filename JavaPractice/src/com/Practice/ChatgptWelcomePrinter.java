package com.Practice;

public class ChatgptWelcomePrinter {
	void greetUser(String Name) {
		System.out.println("welcome "+Name);
	}
	static void init() {
		ChatgptWelcomePrinter obj=new ChatgptWelcomePrinter();
		obj.greetUser("kaveri");
//		System.out.println(my);
		
	}
	public static void main(String[] args) {
		init();
	}

}
