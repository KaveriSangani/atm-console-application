package com.stringhandling;

public class ReverseByStringbuf {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("kaveri");
		System.out.println(sb.reverse());
//		sb.append(12.8);
		System.out.println(sb);
//		sb.append(true);
		System.out.println(sb);
		sb.delete(0, 3);
		System.out.println(sb);
		
		StringBuffer sb2=new StringBuffer();
		sb2.ensureCapacity(17);
		System.out.println(sb2.capacity());

	}

}
