package com.stringhandling;

public class Test4 {

	public static void main(String[] args) {
		System.out.println("main method started");
		String str="java is simple in java vcube";
		System.out.println(str.indexOf('i')); //5
		
		System.out.println(str.lastIndexOf('i')); //15
		
		System.out.println(str.indexOf('a',2));// a->first a to(index 1) to 2 reprents 2nd place of a 
		
		System.out.println(str.indexOf('i',str.indexOf('i',str.indexOf('i')+1)+1));
		
		System.out.println(str.indexOf("is"));
		System.out.println(str.lastIndexOf("java"));
		
		System.out.println("*********************************");
		
		String s2="java"; //scp
		String s1=new String("java"); //heap area
		System.out.println(s1==s2); //false
		s1=s1.intern(); //true
//		s2=s2.intern(); //false
//		s1.intern(); //false
		System.out.println(s1==s2); //true
		
		System.out.println("***********************************");
		String s3="";
		String s4=" ";
		String s5=null;
		String s6="Srikanth";
		
//		Returns true if the string is empty or contains only white space codepoints, otherwise false.
		System.out.println(s3.isBlank()); //true
//		Returns true if, and only if, length() is 0.
		System.out.println(s3.length()); //0
		System.out.println(s3.isEmpty()); //true
		
		System.out.println("***************black****************");
		System.out.println(s4.isBlank());
		System.out.println(s4.isEmpty());
		
		System.out.println("***************s5*******************");
//		System.out.println(s5.isBlank());  //NullPOinter Exception
//		System.out.println(s5.isEmpty());  //NullPointer Exception
		
		System.out.println("***************s6*******************");
		System.out.println(s6.isBlank());
		System.out.println(s6.isEmpty());
	}

}
