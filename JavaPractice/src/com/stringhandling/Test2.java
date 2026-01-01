package com.stringhandling;
class Employee{
	String name;
	Employee(String name){
		this.name=name;
	}
}
public class Test2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Employee e1=new Employee("valli");
		Employee e2=new Employee("valli");
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		System.out.println(e1.equals(e2));
		System.out.println("*************************");
		
		String s1=new String("ivanshi");
		String s2=new String("ivanshi");
		System.out.println(s1.equals(s2));
		System.out.println(s1==s2);
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		
		System.out.println("***********************************");
		
		String s3="nani";//scp
		String s4="nani";//scp
		System.out.println(s3==s4); // they are store in scp in same obj so true
		System.out.println(s3.equals(s4)); //it's checks the content so it also true
	}

}
