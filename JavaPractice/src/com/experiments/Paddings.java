package com.experiments;

public class Paddings {

	public static void main(String[] args) {
		String s1="ivanshi";
		int a=77;
		String s2="nimmy";
		int b=6;
		String s3="pavi";
		int c=576;
		double d=123.865487;
		System.out.printf("%-30s%04d%n",s1,a);
		System.out.printf("%15s%03d%n",s2,b);
		System.out.printf("%.2f%n",d);
		System.out.printf("%18.3f%n",d);
		System.out.printf("%x%n",a); //hexa
		System.out.printf("%o%n",a); //octa
		
		
	}

}
