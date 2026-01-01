package my.Practice;
import java.util.Scanner;
public class Dinner {
	static void Bill(int amount,double tip_per,int person){
		double total_tip=tip_per*amount;
		System.out.println("total tip amount "+ total_tip);
		double totalAmount=total_tip+amount;
		System.out.println("total Amount "+totalAmount);
		int splitAmount=(int)totalAmount/4;
		System.out.println("after split the amount to each person "+splitAmount);
		int remainingAmount=(int)totalAmount%4;
		System.out.println("remaining amount is "+remainingAmount);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int bill_amount=sc.nextInt();
		double tip=sc.nextDouble();
		int persons=sc.nextInt();
		Bill(bill_amount,tip,persons);
		sc.close();
	}
	

}
