package my.Practice;
import java.util.Scanner;
public class Vehical {
	String name="Train";
	public static void main(String[] args) {
		System.out.println("the main method from vehical");
	}

}
class Bus extends Vehical{
	String name="bus";
	public static void main(String args[]) {
		Bus b=new Bus();
		b.display();
	}
	void display() {
		String name="Red Bus";
		System.out.println("vehical name :"+super.name);
	}
}
class Cars extends Bus{
	String name="car";
	public static void main(String args[]) {
		Cars c=new Cars();
		c.show();
	}
	void show() {
		String name="Kia";
		System.out.println("vehical name :"+name);
	}	
}
class Bike extends Cars{
	String name="Bike";
	public static void main(String args[]) {
		Bike b=new Bike();
		b.details();
	}
	void details() {
		String name="royal & field";
		System.out.println("vehical name :"+super.name);
	}
}

 