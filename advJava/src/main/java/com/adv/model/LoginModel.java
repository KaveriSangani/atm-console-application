package com.adv.model;

public class LoginModel {
	private String userName;
	private String password;
	
	public LoginModel() {
		
	}
	
	public LoginModel(String un,String pwd) {
		String userName=un;
		String password=pwd;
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
		return userName;
	}
}
