package my.Practice;
import java.util.Scanner;
public class UnitConversion {
	int toSeconds(int minutes) {
		int sec=minutes*60;
		return sec;
	}
	int toMinutes(int hours) {
		int min=hours*60;
		return min;
	}
	int hoursToSeconds(int hours) {
		int min=hours*60;
		int sec=min*60;
		return sec;
	}
	int daysToHours(int days) {
		int hour=days*24;
		return hour;
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		UnitConversion uc=new UnitConversion();
		int minutes=sc.nextInt();
		int result1=uc.toSeconds(minutes);
		System.out.println("minutes to seconds :" +result1+" sec");
		System.out.println("********************");
		int hours=sc.nextInt();
		int result2=uc.toMinutes(hours);
		System.out.println("hours to minutes is :"+result2+" min");
		System.out.println("********************");
		int hour=sc.nextInt();
		int result3=uc.hoursToSeconds(hour);
		System.out.println("hours to seconds is :"+result3+" sec");
		System.out.println("********************");
		int days=sc.nextInt();
		int result4=uc.daysToHours(days);
		System.out.println("days to hours :"+result4+" hours");
		
//		
	}
}
