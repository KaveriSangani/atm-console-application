package com.fileio;

import java.io.File;

public class DeletingOfFile {

	public static void main(String[] args) {
		System.out.println("main method started");
		File f=new File("C:\\Users\\kaver\\Notepad\\nani.txt");
		boolean del=f.delete();
		if(del) {
			System.out.println("the file is deleted");
		} 
		else {
			System.out.println("the file is not deleted");
		}

	}

}
