package com.practiceArrays;

public class ArrayCountEvenOdd {

	public static void main(String[] args) {
		int[] arr= {10,21,32,43,54,65};
		int evenCount=0;
		int oddCount=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
		System.out.println("EvenCount "+evenCount);
		System.out.println("Odd Count "+oddCount);

	}

}
