package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class WritingFile {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		char[] ch= {'A','P','p'};
		FileWriter fw=new FileWriter("C:\\Users\\kaver\\Notepad\\Vani.txt");
		fw.write(100);
		fw.write('\n');
		fw.write("Hello");
		fw.write('\n');
		fw.write("vani");
		fw.write('\n');
		fw.write('A');
		fw.write('\n');
		fw.write(ch);
		 
		fw.flush();
		
		
	}

}
