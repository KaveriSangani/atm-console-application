package com.practiceEncapsulation;

public class CustomerDetails extends Customer{
	CustomerDetails(String name,int id,double cost){
		super(name,id,cost);
	}

	public static void main(String args[]) {
		CustomerDetails cd=new CustomerDetails("valli",101,300000);
		cd.show();
		
	}
}
