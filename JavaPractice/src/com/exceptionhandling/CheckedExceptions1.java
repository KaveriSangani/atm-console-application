package com.exceptionhandling;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class CheckedExceptions1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("main method started");
		File f=new File("C:\\Users\\kaver\\Notepad\\CheckedExeFile\\Valli.doc");
		try {
			f.createNewFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("main method ended");
		sc.close();

	}

}
