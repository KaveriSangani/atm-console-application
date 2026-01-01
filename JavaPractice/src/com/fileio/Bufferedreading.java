package com.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Bufferedreading {

	public static void main(String[] args) throws IOException  {
		System.out.println("main method started");
		File f=new File("C:\\Users\\kaver\\Notepad\\Ivanshi.txt");
		FileReader fr=new FileReader(f);
		BufferedReader br=new BufferedReader(fr);
		
		String line=br.readLine();
		
		while(line !=null) {
			System.out.println(line);
			line=br.readLine();
		}
		br.close();
		fr.close();
		

	}

}
