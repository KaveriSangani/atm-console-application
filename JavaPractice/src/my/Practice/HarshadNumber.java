package my.Practice;
import java.util.Scanner;
public class HarshadNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int org=n;
		int rev=0;
		while(n>0) {
			rev +=n%10;
			n=n/10;
		}
		System.out.println(rev);
		if(org%rev==0) {
			System.out.println("it is a harshad number");
		}
		else {
			System.out.println("not a harshad number");
		}
	}

}
