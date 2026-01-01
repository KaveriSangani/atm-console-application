package com.experiments;
import java.util.*;
public class HRCode8Solution {

		    static boolean isAnagram(String a, String b) {
		        
		        if (a.length() != b.length()) return false;
		        
		        a = a.toLowerCase();
		        b = b.toLowerCase();

		        int[] freq = new int[256];
		        
		        for (int i = 0; i < a.length(); i++) {
		            freq[a.charAt(i)]++;
		            freq[b.charAt(i)]--;
		        }

		        for (int x : freq) {
		            if (x != 0) return false;
		        }

		        return true;
		    }

		    public static void main(String[] args) {
		        Scanner scan = new Scanner(System.in);
		        String a = scan.next();
		        String b = scan.next();
		        scan.close();
		        boolean ret = isAnagram(a, b);
		        System.out.println(ret ? "Anagrams" : "Not Anagrams");
		    }
		


	}


