package my.Practice;
import java.util.Scanner;
public class PracticeOnMethods {
	static void method1(Byte a,Byte b) {
		int sum=0;
		sum=a+b;
		System.out.println(sum);
	}
	static void addition(byte a,byte b) {
		byte sum=(byte)(a+b);
		System.out.println(sum);
	}
	static void subtraction(short a,short b) {
		short sub=(short) (a-b);
		System.out.println(sub);
	}
	void evenOrOdd(int number) {
		if(number%2==0) {
			System.out.println("This is a even number");
		}
		else {
			System.out.println("This is a odd number");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		PracticeOnMethods m=new PracticeOnMethods();
		Byte by=Byte.valueOf(sc.nextByte());
		Byte c=Byte.valueOf(sc.nextByte());
		method1(by,c);
		System.out.println("******************************");
		byte a=sc.nextByte();
		byte b=sc.nextByte();
		addition(a,b);
		System.out.println("******************************");
		short a1=sc.nextShort();
		short b1=sc.nextShort();
		subtraction(a1,b1);		
		int num=sc.nextInt();
		m.evenOrOdd(num);
		
		
		
		
		sc.close();
	}

}
		