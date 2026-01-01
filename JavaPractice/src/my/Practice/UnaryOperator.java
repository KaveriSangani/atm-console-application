package my.Practice;

public class UnaryOperator {

	public static void main(String[] args) {
		int i=10;
		int j=i++ + ++i;
		System.out.println("i "+i);
		System.out.println("j "+j);
		
		int k=3;
		int l=--k + k-- + ++k;
		System.out.println("k "+k);
		System.out.println("l "+l);
		
		int x=1;
		int result=x++ - ++x + x-- - --x + x++ + --x + x-- - ++x;
		System.out.println(x);
		System.out.println(result);
		
		int a=2;
		int b=3;
		int c=a++ * b-- + --a * ++b;
		System.out.println("a "+a);
		System.out.println("b "+b);
		System.out.println("c "+c);
	}

}
