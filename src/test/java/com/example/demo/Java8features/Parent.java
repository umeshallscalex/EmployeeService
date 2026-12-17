package com.example.demo.Java8features;

import ch.qos.logback.core.net.SyslogOutputStream;

public class Parent {

    public Parent()
    {
        System.out.println("Parent Constrcutor");
    }
    static void show()
    {
        System.out.println("Child class");
    }
    public void myshow()
    {
        System.out.println("my Parent");
    }
}
