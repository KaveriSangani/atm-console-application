package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class De_Serialization {
	// student object is from serialization
	public static void main(String[] args) throws IOException, ClassNotFoundException {
//		Student s=new Student();
		FileInputStream fis=new FileInputStream("C:\\Users\\kaver\\Notepad\\sattibabu.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Student s1=(Student)ois.readObject();
		System.out.println(s1.sid);
		System.out.println(s1.sname);
		System.out.println(s1.password);
		ois.close();
	}

}
