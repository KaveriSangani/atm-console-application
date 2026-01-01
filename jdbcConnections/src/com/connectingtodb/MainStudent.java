
package com.connectingtodb;

public class MainStudent {

	public static void main(String[] args) {
		Student s=new Student();
		s.setStuId(1);
		JdbcApplication ja=new JdbcApplication();
		ja.deleteStudent(s);

	}

}
