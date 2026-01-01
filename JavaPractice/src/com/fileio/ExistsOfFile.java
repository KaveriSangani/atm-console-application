package com.fileio;

import java.io.File;
import java.io.IOException;

public class ExistsOfFile {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f=new File("C:\\Users\\kaver\\Notepad\\nani.txt");
		if(!f.exists()) {
			boolean isFileCreated=f.createNewFile();
			if(isFileCreated) {
				System.out.println("File has been created successfully");
			}
		}
		else {
			System.out.println("The file is already exists");
		}

	}

}
