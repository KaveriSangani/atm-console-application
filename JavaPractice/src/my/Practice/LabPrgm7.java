package my.Practice;
import java.util.Scanner;
public class LabPrgm7 {
	//printing 1 to 10 numbers
	static void number(int num) {
		num=num+1;
		int value=0;
		int count=0;
		for(int i=0;i<=num;i++) {
			value=i;
		}
		System.out.print(value+" ");
		
		if(num==10) {
			count++;  
		}
		else {
			number(num);
		}
	}
	
	// printing 1 to 100 numbers
	static void number2(char c) {
		int a=c;
		int num=0;
		System.out.println();
		System.out.println(a);
		for(int i=1;i<=a;i++) {
			num=i;
			System.out.println(num+" ");
		}
		
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	number(0);
	char c='d';
	number2(c);
	}

}
