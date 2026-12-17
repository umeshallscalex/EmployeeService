package com.example.demo.Java8features;

public class Square implements Shape{

    int width;
    int height;
    public Square() {
        System.out.println("Square constructor");
    }
    public void setHeight(int height) {
        this.height=width = height;
    }
    @Override
    public void area(int a, int b) {
        System.out.println("Area of Square is: "+(a*b));
    }
}
