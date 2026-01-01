package com.oops.abstraction;

import java.util.Scanner;

public interface Loan {
	
		Scanner sc = new Scanner(System.in);
	    String getEmpAddDetails();
	    double getLoanROI();
	    int getEmpCibilScore();
	    int getEmpAge();
	    double getEmpSal();		
}

