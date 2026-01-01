package com.practiceinheritance;

public class TestEmployee {
	
	public static void main(String[] args) {	
			Manager manager=new Manager("valli",1000000);
			Developer developer=new Developer("pavi",120000);
			Intern intern=new Intern("manju",1500000);
			
			
			double man_sal=manager.calculateBonus();
			System.out.println("manager name :"+manager.name);
			System.out.println("manager salary :"+man_sal);
			
			double dev_sal=developer.calculateBonus();
			System.out.println("developer name :"+developer.name);
			System.out.println("developer salary :"+dev_sal);
			
			double intern_sal=intern.calculateBonus();
			System.out.println("intern name :"+intern.name);
			System.out.println("intern salary :"+intern_sal);
	}

}
