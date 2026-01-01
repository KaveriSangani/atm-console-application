package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class JdbcConnection {

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		System.out.println("main method started");
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase","root","root");
		Statement stmt=con.createStatement();
		String sql="select * from books";
		
		ResultSet rs=stmt.executeQuery(sql);
		while(rs.next()) {
			int bookId=rs.getInt("bookId");
			String Title=rs.getString("Title");
			String Author=rs.getString("Author");
			String PublishedYear=rs.getString("PublishedYear");
			int Price=rs.getInt("Price");
			
			
			System.out.println(rs.getInt("bookId")+" "+rs.getString("Title")+" "+rs.getString("Author")+" "+rs.getString("PublishedYear")+" "+rs.getInt("Price"));
			
			System.out.println("bookid: "+bookId+" Title: "+Title+" Author: "+Author+" PublishYear: "+PublishedYear+" Price: "+Price);
		}
		
	}

}
