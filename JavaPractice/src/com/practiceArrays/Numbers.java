package com.practiceArrays;

import java.util.Scanner;

public class Numbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] nums= {12,17,5,23,-3,56,29};
		System.out.println(nums);
		int sum=0;
		int min=nums[0];//12
		int max=nums[0];//12
		for(int n:nums) {
			System.out.print(n+" ");
		}
		System.out.println("************");
		for(int n:nums) {
			sum +=n;
		}
		System.out.println(sum);
		System.out.println("****************");
		for(int i=nums.length-1;i>0;i--) {
			System.out.print(nums[i]+" ");
		}
		System.out.println("******************");
		for(int i=0;i<nums.length;i++) {
			if(nums[i]<min) {
				min=nums[i];
			}
			if(nums[i]>max) {
				max=nums[i];
			}
		}
		System.out.println(max);
		System.out.println(min);
		
	}

}
