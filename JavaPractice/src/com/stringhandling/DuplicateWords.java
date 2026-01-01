package com.stringhandling;

public class DuplicateWords {

	public static void main(String[] args) {
		        String s = "java is simple java is powerful";
		        String w = "";
		        String r = "";

		        for (int i = 0; i < s.length(); i++) {
		            char ch = s.charAt(i);

		            if (ch != ' ') {
		                w += ch; 
		            } else {
		                if (!r.contains(w)) { 
		                    r += w + " ";
		                }
		                w = ""; 
		            }
		        }
		        if (!r.contains(w)) {
		            r += w;
		        }

		        System.out.println(r);
		    }
		

	

}
