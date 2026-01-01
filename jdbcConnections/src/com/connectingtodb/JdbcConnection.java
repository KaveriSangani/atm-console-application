package com.connectingtodb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JdbcConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("main method started");
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/kaveri","root","root");
		PreparedStatement ps=con.prepareStatement("insert into stud values(?,?,?)");
		ps.setInt(1,7);
		ps.setString(2, "sri valli");
		ps.setString(3,"CSE");
		int n=ps.executeUpdate();
		if(n>0) {
			System.out.println(n+"row(s) inserted");
		}else {
			System.out.println("something went wrong");
		}
	}

}
