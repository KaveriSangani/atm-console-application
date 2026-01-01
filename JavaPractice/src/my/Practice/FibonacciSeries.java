package my.Practice;

public class FibonacciSeries {

	public static void main(String[] args) {
		int n=0;
		int a=0;
		int b=1,c=0;
		System.out.print(a+" "+b+" ");
		while(n<10) {
			c=a+b;
			System.out.print(c+" ");
			a=b;
			b=c;
			n++;
		}

	}

}
