package com.practiceinheritance;

class Rectangle extends Shape {
    int length = 10;
    int breadth = 25;

    @Override
    void area() {   
        int result = length * breadth;
        System.out.println("Area of Rectangle: " + result);
    }
}
