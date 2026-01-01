package com.fileio;

import java.io.File;
import java.io.IOException;

public class MakingDirectory {

	public static void main(String[] args) throws IOException {
		File f=new File("C:\\Users\\kaver\\Notepad\\lucky");
		f.mkdir();
		
		File f1=new File(f,"Valli.txt");
		f1.createNewFile();
	}

}
