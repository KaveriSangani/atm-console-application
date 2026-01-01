package my.Practice;
import java.util.Scanner;
public class AtomarpicNumber {
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		int num=sc.nextInt();
//		int rev=0;int count=0;
//		int s=(int)Math.pow(num,2);
//		System.out.println(s);
//		while(s>0) {
//			int rem=s%10;
//			s=s/10;
//			count++;
//		}
//		rev=s%10;
//		System.out.println(rev);
//		if(rev==num) {
//			System.out.println("it is atomarphic");
//		}
//		else {
//			System.out.println("it's not a atomarphic");
//		}
//		
//		
//	}
//
//}


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int square = num * num;

        // find number of digits in num
        int digits = String.valueOf(num).length();

        // find last 'digits' of square
        int lastDigits = square % (int)Math.pow(10, digits);

        System.out.println("Number: " + num);
        System.out.println("Square: " + square);

        if (lastDigits == num) {
            System.out.println(num + " is an Automorphic Number!");
        } 
        else {
            System.out.println(num + " is NOT an Automorphic Number!");
        }
    }
}