package com.fileio;

import java.io.File;
import java.io.IOException;

public class CreatingFile3 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f=new File("C:\\Users\\kaver\\Notepad","nani.txt");
		boolean isFileCreated=f.createNewFile();
		if(isFileCreated) {
			System.out.println("File has been created successfully");
		}
		else {
			System.out.println("something went wrong");
		}
	}

}
