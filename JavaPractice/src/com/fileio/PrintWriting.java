package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

class Test{
	
}
public class PrintWriting {

	public static void main(String[] args) throws FileNotFoundException {
		System.out.println("main method started");
		PrintWriter pw=new PrintWriter("C:\\Users\\kaver\\Notepad\\ishu.txt");
		
		Test t=new Test();
		pw.print("hello");
		pw.println("good morning ");
		pw.println(100);
		pw.println(true);
		pw.println(123.7278);
		pw.println(89643875426929l);
		pw.println(t);
		
		
		pw.flush();
	}

}
