package com.collectionframework;

public class Customer implements Comparable<Customer>{

	int cId;
	String custName;
	int custAge;
	double custSal;
	Customer(int cId,String custName,int custAge,double custSal){
		this.cId=cId;
		this.custName=custName;
		this.custAge=custAge;
		this.custSal=custSal;
	}
	@Override
	public String toString() {
		return "Customer [cId=" + cId + ", custName=" + custName + ", custAge=" + custAge + ", custSal=" + custSal
				+ "]";
	}
	
	@Override
	public int compareTo(Customer o) {
		if(o.cId<this.cId) {
			return 1;
		}
		else if(o.cId>this.cId) {
			return -1;
		}
		else {
			return 0;
		}
		
	}

	
}
