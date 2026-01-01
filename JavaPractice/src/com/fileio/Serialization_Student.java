package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -371660571783506154L;
	int sid=20;
	String sname="valli";
	transient String password="valli123";
}
public class Serialization_Student{
	public static void main(String args[]) throws IOException {
		System.out.println("main method started ");
		Student s=new Student();
		FileOutputStream fos=new FileOutputStream("C:\\Users\\kaver\\Notepad\\sattibabu.ser");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(s);
		oos.close();
	}
}
