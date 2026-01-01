package my.Practice;
import java.util.Scanner;
public class SpyNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int org=n;
		int rev=0;
		int temp=1;
		while(n>0) {
			rev +=n%10;
			n=n/10;
		}
		while(org>0) {
			temp *=org%10;
			org=org/10;
		}
		if(rev==temp) {
			System.out.println("This number is a spy number");
		}
		else {
			System.out.println("this is not a spy");
		}
	}

}
