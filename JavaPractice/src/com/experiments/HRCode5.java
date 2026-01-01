package com.experiments;
//import java.io.*;
import java.util.*;
import java.text.*;
//import java.math.*;
//import java.util.regex.*;


public class HRCode5 {
	
	    
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        double payment = scanner.nextDouble();
	        scanner.close();

	        // Write your code here.
	        //us
	         NumberFormat us=NumberFormat.getCurrencyInstance(Locale.US);
	        
	         //india
	         Locale indiaLocale = new Locale("en", "IN");
	         NumberFormat india=NumberFormat.getCurrencyInstance(indiaLocale);
	         
	         //china
	         NumberFormat china=NumberFormat.getCurrencyInstance(Locale.CHINA);
	         
	         //france
	         NumberFormat france=NumberFormat.getCurrencyInstance(Locale.FRANCE);
	        
	        System.out.println("US: " + us.format(payment));
	        System.out.println("India: " + india.format(payment));
	        System.out.println("China: " + china.format(payment));
	        System.out.println("France: " + france.format(payment));
	    }
	
}
