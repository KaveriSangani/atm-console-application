package com.collectionframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomerComparable {

	public static void main(String[] args) {
		Customer c1=new Customer(3,"valli",23,50000.00);
		
		List<Customer> custList=new ArrayList<>();
		custList.add(c1);
		custList.add(new Customer(4,"lucky",25,600000.00));
		custList.add(new Customer(6,"pavi",24,650000.00));
		custList.add(new Customer(8,"kavitha",22,900000.00));
		custList.add(new Customer(2,"manju",21,800000.00));
		
		Collections.sort(custList);
		for(Customer cust:custList) {
		System.out.println(cust);
		}

	}

}
