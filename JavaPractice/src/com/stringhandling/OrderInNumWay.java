package com.stringhandling;

public class OrderInNumWay {

	public static void main(String[] args) {
		String str="am2 I1 to4 going3 town6 home5";
		String[] str1=str.split("\\s");
		String[] arr=new String[str1.length];
		for(String s:str1) {
			int lastIndex=s.length()-1;
			char ch=s.charAt(lastIndex);
			int p=ch-'0';			
			String word = s.substring(0, lastIndex);  
            arr[p - 1] = word; 
		}
		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}	
	}
}
