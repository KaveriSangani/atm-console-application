package my.Practice;

import java.util.Scanner;

public class SwitchCase {
	static Scanner sc = new Scanner(System.in);
	public static void main(String args[]) {
		int marks=sc.nextInt();
		int grade=marks/10;
		switch(grade) {
		case 10:
		case 9:
			System.out.println("grade a");
			break;
		case 8:
			System.out.println("grade b");
		case 7:
			System.out.println("grade c");
		case 6:
			System.out.println("grade d");
		case 5:
			System.out.println("grade e");
		default:
			System.out.println("fail"); 
		
		}
	}
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public static void main(String args[]) {
//		char c=sc.next().charAt(0);
//		switch(c) {
//		case 'a'->System.out.println("vowel");
//		case 'e'->System.out.println("vowel");
//		case 'i'->System.out.println("vowel");
//		case 'o'->System.out.println("vowel");
//		case 'u'->System.out.println("vowel");
//		default->System.out.println("consonant");
//		}
//			
//	}
//	
//
//}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	********************************************************
//	public static void main(String args[]) {
//		int amount=sc.nextInt();
//		int total=0;
//		int n=sc.nextInt();
//		switch(n) {
//		case 1: 
//			System.out.println("withdraw..");
//			int amo=sc.nextInt();
//			total=amount+amo;
//			System.out.println(total);
//			break;
//		case 2:
//			System.out.println("deposit..");
//			int a=sc.nextInt();
//			total=amount-a;
//			System.out.println(total);
//			break;
//		case 3:
//			System.out.println("check balance..");
//			System.out.println(total);
//			break;
//		case 4:
//			break;
//		default:
//			System.out.println("invalid credentials");
//			}
//		}
//	}



//	**********************************************************

//	public static void main(String args[]) {
//		int day=sc.nextInt();
//		switch(day) {
//		case 1->System.out.println("monday");
//		case 2->System.out.println("tuesday");
//		case 3->System.out.println("wednesday");
//		case 4->System.out.println("thursday");
//		case 5->System.out.println("friday");
//		case 6->System.out.println("saturday");
//		case 7->System.out.println("sunday");
//		}
//		
//	}	
//}	

//	************************************************************
//	static void pizzaShop(int menu) {
//		switch (menu) {
//		case 1: {
//			System.out.println("1 is for pizza");
//			String size = sc.next();
//			switch (size) {
//			case "s" -> System.out.println("it is 400rs");
//			case "m" -> System.out.println("it is 550rs");
//			case "l" -> System.out.println("it is 700rs");
//			}
//		}
//
//		case 2: {
//			System.out.println("2 for burger and how many u want");
//			int n = sc.nextInt();
//			switch (n) {
//			case 1->System.out.println("one burger is 150rs");
//			case 2->System.out.println("one burger is 500rs with extra cheese");
//			}
//
//		}
//		case 3 :{
//			System.out.println("3 for coffee");
//		}
//		case 4:{
//			System.out.println("4 for exit");
//		}
//
//		}
//
//	}
//
//	public static void main(String[] args) {
////		String sym=sc.next();
////		calculator(sym);
//		int size = sc.nextInt();
//		pizzaShop(size);
//	}
//
//}

//	*********************************************************************
//	static void calculator(String sym) {
//		int a=sc.nextInt();
//		int b=sc.nextInt();
//		switch (sym){
//		case "+":{
//			System.out.println(a+b);
//			break;
//		}
//		case "-":{
//			System.out.println(a-b);
//			break;
//		}
//		case "*":{
//			System.out.println(a*b);
//			break;
//		}
//		case "/":{
//			System.out.println(a/b);
//			break;
//		}
//		case "%":{
//			System.out.println(a%b);
//			break;
//		}
//	  }
//	}
//	public static void main(String[] args) {
//		String sym=sc.next();
//		calculator(sym);
//	}
//
//}
