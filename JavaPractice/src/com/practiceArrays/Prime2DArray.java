package com.practiceArrays;

public class Prime2DArray {

	public static void main(String[] args) {
		int[][] arr= {{10,20,30},{40,50,60},{70,80,90}};
		int prime=2;
		int[][] arr2=new int[3][3];
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr[i].length;j++) {
				int temp=i+j;
				boolean status=true;
				if(temp<2) {
					status=false;
				}
				else{
					for(int k=2;k<temp/2;k++) {
					if(temp%k==0) {
						status=true;
						break;
					}
				}
				}
				
				if(status) {
					arr2[i][j]=prime;
					prime = NextPrimeNumber(prime); // get next prime number
                } else {
                    arr2[i][j] = arr[i][j];
                
				}
			}
			
		}
		for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }
		
	}
	 static int NextPrimeNumber(int prime) {
	        int num = prime + 1;
	        while (true) {
	            boolean flag = true;
	            for (int i = 2; i <= num/2; i++) {
	                if (num % i == 0) {
	                    flag = false;
	                    break;
	                }
	            }
	            if (flag) return num;
	            num++;
	        }
	    }

}
