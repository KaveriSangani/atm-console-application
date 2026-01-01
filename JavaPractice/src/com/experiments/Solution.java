package com.experiments;
import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    static boolean isAnagram(String a, String b) {
    boolean status=false;
       int[] freq=new int[256];
       int[] freq1=new int[256];
       for(int i=0;i<a.length();i++){
            int c=a.charAt(i);
            freq[c]++;
            int ch=b.charAt(i);
            freq1[ch]++;
       }
       Arrays.sort(freq);
       Arrays.sort(freq1);
       if(Arrays.equals(freq,freq1)) {
    	   status=true;
       }
       else {
    	   status=false;
       }
	   return status;
    }

  public static void main(String[] args) {
    
        Scanner scan = new Scanner(System.in);
        String a = scan.next();
        String b = scan.next();
        scan.close();
        boolean ret = isAnagram(a, b);
        System.out.println( (ret) ? "Anagrams" : "Not Anagrams" );
    }
}
