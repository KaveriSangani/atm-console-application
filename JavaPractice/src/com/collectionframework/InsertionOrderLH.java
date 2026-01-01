package com.collectionframework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class InsertionOrderLH {

	public static void main(String[] args) {	
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Set<String> linkNames=new LinkedHashSet<>();
		Set<String> hashNames=new HashSet<>();
		for(int i=0;i<n;i++) {
			String name=sc.next();
			hashNames.add(name);
			linkNames.add(name);
		}

		System.out.println("LinkedHashSet "+linkNames); //insertion oreder preserved
		System.out.println("HashSet "+hashNames); //based ascii values 
		

	}

}
