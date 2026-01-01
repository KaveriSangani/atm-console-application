package com.experiments;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferRead {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine().trim());
		br.close();
		for(int i=0;i<=10;i++) {
			int m=N*i;
			System.out.println(N+" * "+i+" = "+m);
		}
	}

}
