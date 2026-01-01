package com.practiceArrays;

public class ElementsFrequency {

	public static void main(String[] args) {
		int[] arr = { 4, 5, 4, 6, 5, 4, 7, 6 };
		boolean[] s = new boolean[arr.length];
		for (int i = 0; i < arr.length; i++) {
			if (s[i])
				continue;
			int count = 1;

			for (int j = i+1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					s[j] = true;
				}
			}
			
				System.out.println(arr[i] + " = " + count);
			
			
		}
		
	}

}
