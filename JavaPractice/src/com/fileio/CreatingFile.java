package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CreatingFile {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");
		FileWriter fw=new FileWriter("C:\\Users\\kaver\\Notepad\\message.txt"); 
		fw.write("Java is simple");
		fw.flush();

		File f=new File("C:\\Users\\kaver\\Notepad\\message.txt");
		FileReader fr=new FileReader(f);
		int i=fr.read();
		while(i !=-1) {
			System.out.print((char)i);
			i=fr.read();
			Thread.sleep(300);
		}
	}

}
