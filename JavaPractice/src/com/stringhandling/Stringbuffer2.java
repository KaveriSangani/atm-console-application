package com.stringhandling;

public class Stringbuffer2 {

	public static void main(String[] args) {
		StringBuffer sb1=new StringBuffer("kaveri");
		System.out.println(sb1);
		System.out.println(sb1.capacity());
		
		StringBuffer sb2=new StringBuffer();
		sb2.append("sri valli");
		System.out.println(sb2);
		System.out.println(sb2.capacity());
		
		StringBuffer sb3=new StringBuffer();
		sb3.append("srivanisrivanisri");
		System.out.println(sb3);
		System.out.println(sb3.capacity());
		
		StringBuffer sb4=new StringBuffer();
		sb4.append("srivanisrivanisrivanisrivanisrivani");
		System.out.println(sb4.length());
		System.out.println(sb4.capacity());
		
		StringBuffer sb5=new StringBuffer("ishu");
		sb5.append("srivallisrivallisr");
		System.out.println(sb5.capacity()); //42-> appending 16+4 ishu=20 then 20*2+2=42
		
		StringBuffer sb6=new StringBuffer("ishu");
		sb6.append("srivallisrivallisrivallisrivallisrivalli");
		System.out.println(sb6.capacity());
		
		
		//new append
		StringBuffer sb7=new StringBuffer();
		sb7.append("srivallisrivalli");
		sb7.append("srivallisrivallisri");
		sb7.append("valli");
		System.out.println(sb7);
		System.out.println(sb7.capacity());
		
		StringBuffer sb8=new StringBuffer(32);
		sb8.append("hello");
		sb8.ensureCapacity(100);
		System.out.println(sb8.capacity());
		
	}

}
