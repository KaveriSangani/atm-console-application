package com.Practice;
public class NumberSum {		
				int sum=0;
				static void sumOfDigits(int number) {
					NumberSum sd=new NumberSum();
					while(number>0) {
						
						int rem= number%10;
						sd.sum +=rem;
						number=number/10;
					}
					System.out.println(sd.sum);
				}
				public static void main(String argd[]) {
					sumOfDigits(1883);
				}
			}

