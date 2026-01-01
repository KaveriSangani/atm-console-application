package my.Practice;
public class Datatype {
	int a=10;
	static int b=20;
	int c=a+b;
	public static void main(String args[]) {
		Datatype type=new Datatype();
		System.out.println(type.c);
		System.out.println(new Datatype().b);
		int height=50;
		System.out.println(height);
		test1(70);
	}
	public static void test1(int height) { //parameter variable
		System.out.println(height);
	}
}
