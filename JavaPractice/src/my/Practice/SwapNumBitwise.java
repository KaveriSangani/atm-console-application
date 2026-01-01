package my.Practice;
import java.util.Scanner;
public class SwapNumBitwise {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int x=num1^num2;
		num1=x^num1;
		num2=x^num1;
		System.out.println(num1);
		System.out.println(num2);
		
		num1=num1^num2;
		num2=num1^num2;
		num1=num1^num2;
		System.out.println(num1+" "+num2);
	}
}
