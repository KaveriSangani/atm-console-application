package com.practiceEncapsulation;

public class Customer {
	private String name;
	private int id;
	private double cost;
	Customer(String name,int id,double cost){
		this.name=name;
		this.id=id;
		this.cost=cost;
	}
	void show() {
		System.out.println("name :"+name);
		System.out.println("id :"+id);
		System.out.println("cost :"+cost);
	}
}
