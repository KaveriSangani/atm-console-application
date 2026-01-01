package com.practiceinheritance;

public class StudentClone implements Cloneable{

	public static void main(String[] args) throws CloneNotSupportedException   {
		StudentClone s=new StudentClone();
		System.out.println(s);
		StudentClone s1=new StudentClone();
		System.out.println(s1);
		Object obj=s1.clone();
		StudentClone s2=s1;
		System.out.println(s2);
		System.out.println(obj);
		System.out.println(s1.equals(obj));
		int a=0x36baf30c;
		System.out.println(a);
		System.out.println(s.hashCode());
		System.out.println(s1.hashCode());
		System.out.println(s1.getClass());
		System.out.println(s.getClass());
		
		

	}

}
