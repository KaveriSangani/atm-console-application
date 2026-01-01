package com.adv.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.adv.model.LoginModel;
import com.adv.model.Student;
import com.adv.utility.DBConnection;

public class StudentDAO implements StudentInterface{
	static String status ="fail";
	@Override
	public String insertStudent(Student s) {
		
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into studentReg values(?,?,?,?)");
			ps.setString(1,s.getUserName());
			ps.setString(2, s.getFirstName());
			ps.setString(3,s.getLastName());
			ps.setString(4,s.getPassword());
			int n=ps.executeUpdate();
			if(n>0) {
				status="success";
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String selectStudentByUsername(LoginModel lm) {
		int count=0;
		
		try {
			Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from studentReg where userName=? and password=?");
			ps.setString(1,lm.getUserName());
			ps.setString(2,lm.getPassword());
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				count++;
			}
			if(count>0) {
				status="success";
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
	
}
