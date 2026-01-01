package com.experiments;
import java.io.*;
import java.util.*;
public class Code2 {
	        static Scanner sc=new Scanner(System.in);
	        static boolean flag=true;
	        static int h=sc.nextInt();
	        static int b=sc.nextInt();
	        static {
	             if(h <= 0 || b <= 0){
	               flag=false;
	               System.out.println("java.lang.Exception: Breadth and height must be positive");
	            }
	        }   
	    public static void main(String[] args) {
	      if(flag){
	        int a=h*b;
	        System.out.println(a);
	      }
	        
	        sc.close();
	    }
	}


