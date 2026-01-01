package com.fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Filewrite {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		char[] ch= {'A','P','P'};
		File f=new File("C:\\Users\\kaver\\Notepad\\CheckedExeFile\\kaveri.txt");
		FileWriter fw=new FileWriter(f);
		fw.write('A');
		fw.write("\n");
		fw.write("Hello");
		fw.write("\n");
		fw.write(123);
		fw.write("\n");
		fw.write(ch);
		fw.flush();
		
	}

}
