package com.experiments;

import java.util.Scanner;

public class HRCode1 {


	    public static void main(String[] args) {
	        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
	        Scanner in=new Scanner(System.in);
	        int i=1;
	        while(in.hasNextLine()){
	            String str=in.nextLine();
	            System.out.println(i+" "+str);
	        }
	        
	        
	        
	        in.close();
	    }
	}


