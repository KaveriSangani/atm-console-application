package com.connectingtodb;

//import java.sql.SQLException;

public interface JdbcConnectionInter {
	public void insertStudent(Student s);
	public void updateStudent(Student s);
	public void deleteStudent(Student s);
}
