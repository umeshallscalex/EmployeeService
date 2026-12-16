package com.example.demo.Java8features;

import java.time.LocalDateTime;

public class LocalDateTimeExample {

    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.of(2026, 7, 9, 14, 30);
        System.out.println(dt);

        LocalDateTime dt2 = LocalDateTime.now();
        System.out.println(dt2);
    }
}
