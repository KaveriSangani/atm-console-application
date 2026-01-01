package com.collectionframework;

import java.util.ArrayList;
import java.util.Collection;

public class Collection2 {

	public static void main(String[] args) {
		Collection<String> boys=new ArrayList<>();
		boys.add("manoj");
		boys.add("nani");
		boys.add("raju");
		boys.add("ramu");
		boys.add("sattibabu");
		boys.add("venkatesh");
		
		Collection<String> girls=new ArrayList<>();
		girls.add("ishu");
		girls.add("valli");
		girls.add("manju");
		girls.add("pavi");
		girls.add("shanthi");
		girls.add("lucky");
		
		
//		boys.clear();
//		System.out.println(boys);
		
		
		Collection<String> students=new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);
		
		students.removeAll(girls);
//		System.out.println(boys.contains("manoj"));
//		System.out.println(students);
		System.out.println(students.containsAll(boys));
		
		for(String stud:students) {
			System.out.println(stud) ;
		}
		
	}

}
