package com.fileio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	int id=126;
	String name="valli";
	String password="valli777";
}
public class Serialization {

	private static String password;

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		System.out.println("main method started...");
		Employee emp=new Employee();
		FileOutputStream fos=new FileOutputStream("C:\\Users\\kaver\\Notepad\\lucky.ser");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(emp);
		
		FileInputStream fis=new FileInputStream("C:\\Users\\kaver\\Notepad\\lucky.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Employee emp1=(Employee) ois.readObject();
		System.out.println(emp1.id);
		System.out.println(emp1.name);
		System.out.println(emp1.password);
		
		
		

	}

}
