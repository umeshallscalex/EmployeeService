package com.example.demo.Java8features;

public class Rectangle implements Shape
{
       public Rectangle()
       {
           System.out.println("Rectangle constructor");
       }

    @Override
    public void area(int a, int b) {
        System.out.println("Area of Rectangle is=" + (a * b));
    }


}