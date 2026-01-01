package my.Practice;
import java.util.Scanner;
public class MagicNumber {
	static void findMagicNum(int num) {
		int rem=0;int sum=0;
		while(num>0) {
			rem +=num%10;
			num=num/10;
		}
		while(rem>0) {
			sum +=rem%10;
			rem=rem/10;
		}
		if(sum==1) {
			System.out.println("it is amagic number"); 
			
		}
		else {
			System.out.println("not a magic number");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		findMagicNum(num);

	}

}
