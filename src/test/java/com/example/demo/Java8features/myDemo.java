package com.example.demo.Java8features;

public class myDemo implements  FunctionalDemo{
    @Override
    public void display(String message) {
        System.out.println("Message: " + message);
    }
}
