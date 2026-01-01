package com.connectingtodb;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbUtility {
	Connection con=null;
	public Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/kaveri","root","root");
		}
		catch(Exception e) {
			System.out.println("not connected");
		}
		return con;
	}
}
