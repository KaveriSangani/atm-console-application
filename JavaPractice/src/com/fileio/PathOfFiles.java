package com.fileio;

import java.io.File;
import java.io.IOException;

public class PathOfFiles {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f=new File("C:\\Users\\kaver\\Notepad\\Ivanshi.txt");
		
		System.out.println(f.getAbsolutePath());//file
		System.out.println(f.getCanonicalPath());//file
		
		System.out.println(f.getAbsoluteFile());//String
		
		
		System.out.println(f.getFreeSpace());
		System.out.println(f.getTotalSpace());
		

	}

}
