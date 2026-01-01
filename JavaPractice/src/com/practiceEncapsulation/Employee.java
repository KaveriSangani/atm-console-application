package com.practiceEncapsulation;

class Employee {
	private int eid;
	private String empname;
	private int age;
	private double salary;
	private String email;
	private String password;
	private String username;
	private String firstname;
	
	public void setEid(int eid) {
		this.eid=eid;
	}
	public int getEid() {
		return eid;
	}
	public void setEmpName(String empname) {
		this.empname=empname;
	}
//	public String getEmpName() {
//		return empname;
//	}
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	public void setSalary(double salary) {
		this.salary=salary;
	}
	public double getSalary() {
		return salary;
	}
	public void setPassword(String password) {
		this.password=password;
	}
	public String getPassword() {
		return password;
	}
	public void setUsername(String username) {
		this.username=username;
	}
	public String getUsername() {
		return username;
	}
	public Employee(String firstname,int eid) {
		this.firstname=firstname;
		this.eid=eid;
	}
	
	public void displayInfo() {
		System.out.println("name :"+firstname+" eid :"+eid);
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
}
