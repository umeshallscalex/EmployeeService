package com.example.demo.Java8features;

public class ApplicationDemo {

    public static void main(String[] args) {
        myDemo demo = new myDemo();
        demo.display("Umesh here");

        FunctionalDemo d2=(msg)-> System.out.println("Message: " + msg);

        d2.display("Hello, World!");

    }


}
