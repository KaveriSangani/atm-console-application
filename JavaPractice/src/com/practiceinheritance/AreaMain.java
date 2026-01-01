package com.practiceinheritance;

public class AreaMain {

    public static void main(String[] args) {
        Shape s1 = new Circle();      // upcasting
        Shape s2 = new Rectangle();   // upcasting

        s1.area();  // Calls Circle's area()
        s2.area();  // Calls Rectangle's area()
    }
}
