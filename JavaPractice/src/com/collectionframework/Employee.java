package com.collectionframework;

public class Employee implements Comparable<Employee>{

	int eId;
	String empName;
	int empAge;
	double empSal;
	public Employee(int eId, String empName, int empAge, double empSal) {
		super();
		this.eId = eId;
		this.empName = empName;
		this.empAge = empAge;
		this.empSal = empSal;
	}
	@Override
	public String toString() {
		return "Employee [eId=" + eId + ", empName=" + empName + ", empAge=" + empAge + ", empSal=" + empSal + "]";
	}
	@Override
	public int compareTo(Employee e) {
		return (this.empName.compareTo(e.empName));
	}
	
	
}
