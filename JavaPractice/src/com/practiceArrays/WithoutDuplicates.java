package com.practiceArrays;

import java.util.Scanner;

public class WithoutDuplicates {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int size = sc.nextInt();
		int[] arr = new int[size];

		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		System.out.println("Unique elements are:");

		for (int i = 0; i < size; i++) {
			boolean isDuplicate = false;

			// check if element appeared before
			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					isDuplicate = true;
					break;
				}
			}

			if (!isDuplicate) {
				System.out.print(arr[i] + " ");
			}
		}

		sc.close();
	}
}
