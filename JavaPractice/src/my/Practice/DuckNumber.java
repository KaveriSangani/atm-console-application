package my.Practice;
import java.util.Scanner;
public class DuckNumber {
	static void isDuck(String num) {
		if(num.charAt(0)=='0') {
			System.out.println("Not a duck number");
			return;
		}
		boolean duck=false;
		for(int i=1;i<num.length();i++) {
			if(num.charAt(i)=='0') {
				duck=true;
				break;
			}
		}
		if(duck) {
			System.out.println("is a duck number");
		}
		else {
			System.out.println("not a duck number");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String num=sc.nextLine();
		isDuck(num);
	}
}
