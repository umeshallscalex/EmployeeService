package com.example.demo.Java8features;

@FunctionalInterface
public interface FunctionalDemo {

    public void display(String message);
    default public void add(String message)
    {
        System.out.println("Default method called with message: " + message);
    }

    static void  test() {
        System.out.println("Testing functional interface methods.");
        };
}
