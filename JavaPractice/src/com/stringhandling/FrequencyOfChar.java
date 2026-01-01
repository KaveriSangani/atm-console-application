package com.stringhandling;

public class FrequencyOfChar {

	public static void main(String[] args) {
		System.out.println("main method started");
		String str="programming";
		boolean[] arr=new boolean[str.length()];
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(arr[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<str.length();j++) {
				
				if(str.charAt(j)==c) {
					count++;
					arr[j]=true;
				}
			}
			System.out.println(c+" "+count);
		}	
	}
}
