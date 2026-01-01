package com.stringhandling;

public class RemoveDuplicates {

	public static void main(String[] args) {
		String str="Programming";
		String str1=str.toLowerCase().trim();
		boolean[] isvisit=new boolean[str1.length()];
		String r="";
		for(int i=0;i<str1.length();i++) {
			char c=str1.charAt(i);
			if(!isvisit[i]) {
				r +=c;
				isvisit[i]=true;
			}
			
			for(int j=i+1;j<str1.length();j++) {
				if(c==str1.charAt(j)) {
					isvisit[j]=true;
				}
			}
			
		}
		System.out.println(r);

	}

}
