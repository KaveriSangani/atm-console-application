package my.Practice;
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;
import java.util.Scanner.*;

public class Rangee {
            static int B,H;
            static boolean flag =false;
            static {
            	Scanner sc=new Scanner(System.in);
            	B=sc.nextInt();
            	H=sc.nextInt();
            	if(B>0 && H>0) {
            		flag=true;
            	}
            	else {
            		System.out.println("exception error");
            	}
            }

	public static void main(String[] args){
			if(flag){
				int area=B*H;
				System.out.print(area);
			}
			
		}//end of main

	}//end of class

//	public static void main(String[] args) {
//		System.out.println(Integer.MIN_VALUE);
//		System.out.println(Integer.MAX_VALUE);
//	}


