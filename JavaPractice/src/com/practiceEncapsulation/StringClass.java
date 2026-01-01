package com.practiceEncapsulation;
class Hello{
	int id=9;
	String name="sri valli";
	int age=21;
	public String toString() {
		return "Employee Details - Id: "+id+" name: "+name;
	}
}
public class StringClass {
	
	public static void main(String[] args) {
		StringClass s=new StringClass();
		Hello h=new Hello();
		System.out.println(h);
		System.out.println(s);
		
	}

}
