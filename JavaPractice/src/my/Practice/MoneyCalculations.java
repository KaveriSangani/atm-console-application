package my.Practice;
import java.util.Scanner;
public class MoneyCalculations {
	void getThousands(int amount) {
		int rem=amount/1000;
		int rev=amount%1000;
		System.out.println("the thousands notes are :"+rem*1000);
		getHundreds(rev);
		
	}
	void getHundreds(int rev) {
		int rem=rev/100;
		int rev1=rev%100;
		System.out.println("the hundreds notes are :"+rem*100);
		getTens(rev1);
	}
	void getTens(int rev1) {
		int rem=rev1/10;
		int rev2=rev1%10;
		System.out.println("the tens notes are :"+rem*10);
		getOnes(rev2);
	}
	void getOnes(int rev2) {
		System.out.println("The ones are:"+rev2);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		MoneyCalculations m=new  MoneyCalculations();
		int num=sc.nextInt();
	    m.getThousands(num);
	}

}
