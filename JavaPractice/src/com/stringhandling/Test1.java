package com.stringhandling;

public class Test1 {
	Test1(String name){
		
	}
	public static void main(String[] args) {
		String s1="virat";
		s1=s1.concat(" kohli");
		System.out.println(s1);
		String s=new String("valli");
		String t=new String("valli");
		System.out.println(s.equals(t)); // it checks the content
		Test1 t1=new Test1("hello");
		Test1 t2=new Test1("hello");
		System.out.println(t1==t2); // it checks the address
	}

}

