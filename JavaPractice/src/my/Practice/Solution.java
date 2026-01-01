package my.Practice;
import java.util.*;
import java.io.*;
class Solution{
    public static void main(String []argh){
        Scanner sc = new Scanner(System.in);
//        int t=sc.nextInt();
//        for(int i=1;i<=t;i++){
            
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();
            int sum=0;
            for(int j=1;j<=n;j++){
                 sum=sum+(int)(Math.pow(2,j-1))*b;
                 System.out.print((a+sum)+" ");
       }
            System.out.println("");
//        }
             
            }
 }
