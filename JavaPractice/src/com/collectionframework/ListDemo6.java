package com.collectionframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo6 {

	public static void main(String[] args) {
		Employee emp1=new Employee(1,"kaveri",23,600000);
		Employee emp2=new Employee(6,"prema",21,900000);
		Employee emp3=new Employee(2,"setha",22,600000);
		Employee emp4=new Employee(4,"yashu",22,800000);
		Employee emp5=new Employee(3,"moulika",23,700000);
		List<Employee> l=new ArrayList<>();
		l.add(emp1);
		
		l.add(emp2);
		l.add(emp3);
		l.add(emp4);
		l.add(emp5);
//		System.out.println(l);
		System.out.println();
		Collections.sort(l);
		for(Employee l1:l) {
			System.out.println(l1);
		}

	}

}
