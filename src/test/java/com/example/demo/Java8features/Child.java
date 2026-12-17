package com.example.demo.Java8features;

import ch.qos.logback.core.net.SyslogOutputStream;

public class Child extends Parent   {

    public Child()
    {
        System.out.println("Child Constrcutor");
    }

    static void  show()
    {
        System.out.println("Child class");
    }

    public void myshow()
    {
        System.out.println("my Parent");
    }

}
