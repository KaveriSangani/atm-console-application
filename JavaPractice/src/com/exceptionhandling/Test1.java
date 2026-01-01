package com.exceptionhandling;

public class Test1 {
    public static void main(String[] args) {
        try {
            System.out.println(10 / 0); // throws java.lang.ArithmeticException
        } 
        catch (ArithmeticException e) { // catching java.lang.ArithmeticException
            System.out.println("Caught: " + e);
        }
    }
}
