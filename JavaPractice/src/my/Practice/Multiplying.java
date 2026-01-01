package my.Practice;
import java.util.Scanner;
public class Multiplying {
	static void isDivide(int num) {
		int org=num;
		for(int i=1;i<=num;i++) {
			if(i%3==0 && i%5==0) {
				System.out.println(i+" fizz & buzz");
			}
			else if(i%3==0) {
				System.out.println(i+" fizz");
			}
			else if(i%5==0) {
				System.out.println(i+" buzz");
			}
		}	
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		isDivide(num);

	}

}
