package com.stringhandling;

public class CharacterFrequency {
	public static void main(String args[]) {
		String str="programming";
		boolean[] isvisited=new boolean[str.length()];
		for(int i=0;i<str.length();i++) {
			char ci=str.charAt(i);
			if(isvisited[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<str.length();j++) {
				char cj=str.charAt(j);
				if(ci==cj) {
					count++;
					isvisited[j]=true;
				}
			}
			System.out.println(ci+" -> "+count);
		}
	}
}
