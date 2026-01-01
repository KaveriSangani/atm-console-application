package com.adv.dao;

import com.adv.model.LoginModel;
import com.adv.model.Student;

public interface StudentInterface {
	public String insertStudent(Student s);
	public String selectStudentByUsername(LoginModel lm);
}
