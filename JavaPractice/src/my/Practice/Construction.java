package my.Practice;
import java.util.Scanner;
public class Construction {
	double areaOfCircle(double r) {
		double circle=Math.PI*r*r;
		return circle;
	}
	double areaOfRectangle(double length, double width) {
		double rectangle=length*width;
		return rectangle;
	}
	double areaOfTriangle(double base, double height) {
		double triangle=(base*height)/2;
		return triangle;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Construction c=new Construction();
		System.out.println("give the values for circle");
		double r=sc.nextDouble();
		System.out.println("the area of circle is :" +c.areaOfCircle(r));
		
		System.out.println("give the values for rectangle");
		double l=sc.nextDouble();
		double h=sc.nextDouble();
		System.out.println("the area of rectangle is :"+c.areaOfRectangle(l,h));
		
		System.out.println("give the values for triangle");
		double b=sc.nextDouble();
		System.out.println("the area of triangle is :"+c.areaOfTriangle(b,h));
	}
}
