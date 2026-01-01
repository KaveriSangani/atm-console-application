package com.stringhandling;

public class Test3 {

	public static void main(String[] args) {
		String[] names= {"Valli","Nani","Ivanshi","Manju","Pavi","Manoj","Kaveri","Shanti","Sravani"};
		for(String name:names) {
//			if(name.toLowerCase().contains("s") && name.toLowerCase().contains("i")) {
//				System.out.println(name);
//			}
//			if(name.toLowerCase().contentEquals("ivanshi")) {
//				System.out.println(name);
//			}
//			if(name.toLowerCase().contains("n") && name.endsWith("i")) {
//				System.out.println(name);
//			}
			if(name.toLowerCase().contains("s") && name.toLowerCase().endsWith("i") && name.toLowerCase().startsWith("i")) {
				System.out.println(name);
			}
			
		}

	}

}
