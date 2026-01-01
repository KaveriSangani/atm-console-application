package com.collectionframework;

import java.util.Enumeration;
import java.util.Vector;

public class ListDemo9 {

	public static void main(String[] args) {
		Vector<String> v=new Vector<>();
		v.add("Mango");
		v.add("banana");
		v.add("Apple");
		v.add("Grapes");
		
		Enumeration<String> enr=v.elements();
		
		while(enr.hasMoreElements()) {
			System.out.println(enr.nextElement());
		}
		
//		System.out.println(v);+

	}

}
