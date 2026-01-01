package my.Practice;
import java.util.Scanner;
public class ATMpin {
	void reverseAtmPin(int Pin) {
		int rem=Pin%10;
		Pin=Pin/10;
		int rev=rem*10+Pin;
		System.out.println(rev);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int Pin=sc.nextInt();
		ATMpin atm=new ATMpin();
		atm.reverseAtmPin(Pin);
	}
}
