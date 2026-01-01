package com.Practice;
public class PracticeProgram {
	
	  static int count=0;
	  {
		 count++; 
	  }
	public static void main(String[] args) {
	System.out.println("counting the objects");
	PracticeProgram p1=new PracticeProgram();
	PracticeProgram p3=new PracticeProgram();
	PracticeProgram p5=new PracticeProgram();
	
	System.out.println(count);
	
	}

}
