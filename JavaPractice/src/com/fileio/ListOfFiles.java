package com.fileio;

import java.io.File;

public class ListOfFiles {

	public static void main(String[] args) {
		System.out.println("main method started...");
		File f=new File("C:\\Users\\kaver\\html tutorial\\portfolio");
		int count=0;
		String[] list=f.list();
		for(String str:list) {
			System.out.println(str);
			count++;
		}
		System.out.println("all files count "+count);
		
		String str="java is simple in vcube without any doubt";
		String[] words=str.split("");
		for(String word:words) {
			System.out.println(word);
		}
		
	}

}
