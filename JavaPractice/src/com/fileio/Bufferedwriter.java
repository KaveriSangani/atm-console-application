package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Bufferedwriter {

	public static void main(String[] args) throws IOException  {
		System.out.println("main method started");
		FileWriter fw=new FileWriter("C:\\Users\\kaver\\Notepad\\nani.txt");
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write("good morning");
		bw.append("have a nice day");
		
//		bw.write(97);
//		bw.newLine();
//		bw.write(98);
//		bw.newLine();
//		bw.write('A');
//		bw.newLine();
//		bw.write("hello");
//		bw.newLine();
//		bw.write("hi ishu");
		
		bw.flush();
		bw.close();
		fw.close();

	}

}
