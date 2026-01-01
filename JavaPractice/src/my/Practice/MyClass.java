package my.Practice;

public class MyClass {
	public String color="red";
	public int speed=120;
	public void drive() {
		System.out.println("the "+color +" car driving in "+speed+ " speed");
		
	}
	public static void main(String args[]) {
		MyClass car=new MyClass();
		car.drive();
		
	}
}
