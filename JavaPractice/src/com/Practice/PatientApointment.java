package com.Practice;
import java.util.Scanner;
public class PatientApointment {
    static String PatientName;static int PatientId;static int Age;
    static double mobileNo;static String Diseases;static String add;
    static void patientDetails() {
    	PatientName="Vinnu";
    	PatientId=121;
    	Age=25;
    	mobileNo=912345678;
    	Diseases="fever";
    	add="KpHb";
    }
    void show() {
    	patientDetails();
    	System.out.println("PatientName :"+PatientName);                        
    	System.out.println("PatientId :"+PatientId);
    	System.out.println("age :"+Age);
    	System.out.println("mobileNo :"+ mobileNo);
    	System.out.println("Diseases :"+Diseases);
    	System.out.println("address :"+add);
    }
	public static void main(String[] args) {
		PatientApointment pa=new PatientApointment();
		pa.show();
		Scanner sc=new Scanner(System.in);
		String PatientName=sc.next();
		int PatientId=sc.nextInt();
	}

}
