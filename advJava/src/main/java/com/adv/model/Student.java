package com.adv.model;

public class Student {
	private String firstName;
	private String lastName;
	private String userName;
	private String password;
	
	public Student() {
		
	}
	
	public Student(String fn,String pwd,String un,String ln) {
		this.firstName=fn;
		this.password=pwd;
		this.lastName=ln;
		this.userName=un;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public String toString() {
		return firstName+" : "+ lastName +" : "+userName;
	}
}
