package com.practiceinheritance;

class Circle extends Shape {
    int radius = 5;

    @Override
    void area() {   // overriding the area() method
        double result = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}