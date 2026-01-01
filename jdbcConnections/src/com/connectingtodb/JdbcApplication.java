package com.connectingtodb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class JdbcApplication implements JdbcConnectionInter{

	public void insertStudent(Student s) {
		try {
			DbUtility db=new DbUtility();
			Connection con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?,?)");
			ps.setInt(1,s.getStuId());
			ps.setString(2, s.getName());
			ps.setString(3,s.getBranch());
			ps.setInt(4,s.getMarks());
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println(n+"row(s) inserted");
			}else {
				System.out.println("something went wrong");
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void updateStudent(Student s) {
		try {
			DbUtility db=new DbUtility();
			Connection con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("update student  set name=? where rollno=?");
			ps.setString(1,s.getName());
			int n=ps.executeUpdate();
			if(n>0) {
				System.out.println(n+"row's inserted");
			}
			else {
				System.out.println("something went wrong");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void deleteStudent(Student s) {
		try {
			DbUtility db=new DbUtility();
			Connection con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("delete from student where rollno=?");
			ps.setInt(1, s.getStuId());
			ps.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
