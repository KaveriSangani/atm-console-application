package my.Practice;

public class LabPrgm {
	static {
			method1();
			LabPrgm lb=new LabPrgm();
			lb.instanceMethod2(); 			
	}
	void instanceMethod1() {
		System.out.println("call instance method1");
	}
	void instanceMethod2() {
		System.out.println("call instance method2");
		instanceMethod1();
	}
	static void method1() {
		System.out.println("call static method1");
		method2();
	}
	static void method2() {
		System.out.println("call static method2");
	}
	public static void main(String[] args) {
		
	}
}
