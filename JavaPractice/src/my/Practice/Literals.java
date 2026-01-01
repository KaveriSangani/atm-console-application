package my.Practice;

public class Literals {

	public static void main(String[] args) {
		
//		Decimal literals
		System.out.println("This is are Decimal Literals :");
		int a=123;
		int a1=569;
		int a2=1230;
		System.out.println(a);
		System.out.println(a1);
		System.out.println(a2);
		
		System.out.println("This are octal literals : ");
		int b=0123;
//		it means 0*8^3 + 1*8^2 + 2*8^1 + 3*8^0
//					64+16+3=83
		int b1=0567;
		int b2=0657;
		System.out.println(b);
		System.out.println(b1);
		System.out.println(b2);
		
		System.out.println("This are Hexa Decimals :");
		int c=0x123;
		int c1=0x457;
		int c2=0xABC;
		int c3=0xbee;
		int c4=0xdad;
		int c5=0xbeaf;
		
//		1*16^2 + 2*16^1 + 3*16^0=
		System.out.println(c);
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.out.println(c5);
		
//		Float literals*****************************
		float f1=100;
		float f2=0123;
		float f3=0123.5f;
		float f4=01230F;
		float f5=456F;
		float f6=0x123;
//		float f7=0x123.5F;
		float f8=0xBeaf;
		System.out.println(f1);
		System.out.println(f2);
		System.out.println(f3);
		System.out.println(f4);
		System.out.println(f5);
		System.out.println(f6);
		System.out.println(f8);
		
//		double literals**************************
//		same as float
		System.out.println("double literals values********************");
		double d1=100;
		double d2=0123;
		double d3=0123.5;
		double d4=01230;
		double d5=456;
		double d6=0x123;
//		double d7=0x123.8;
		double d8=0xBeaf;
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		System.out.println(d4);
		System.out.println(d5);
		System.out.println(d6);
		System.out.println(d8);
//		colection characters in double codes is called as string
		String s="java"; //String literals --->SCP
		//SCP --> String Constant Pool --> 1 object
		String s1=new String("kaveri is good girl ");//String object
		//Heap Memory -->2 objects
		System.out.println(s);
		System.out.println(s1);
	}

}
