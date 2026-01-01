package com.experiments;
import java.io.*;
import java.util.*;
public class HRCode9_StringSplit {


        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            String s = scan.nextLine();
            String[] str=s.split("[\\s,!?._'\"@]+");
            int count=0;
            for(String s1:str){
                if (!s1.isEmpty())
                count++;
            }
            System.out.println(count);
            for(String s1:str){
                if (!s1.isEmpty())
                System.out.println(s1);
            }
            scan.close();
        }
    }

