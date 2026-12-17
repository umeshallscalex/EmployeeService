package com.example.demo.Java8features;

// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class ShapeDemo {
    public static void main(String[] args) {
       Shape r= (int a, int b) ->{
           System.out.println("Area of Rectangle is=" + (a * b));
       };
       r.area(4,3);

       Integer a=10;
         Integer b=10;
         if(a==b){
             System.out.println("Both are equal");
         }else{
             System.out.println("Both are not equal");
         }

        Integer c=128;
        Integer d=128;
        if(c==d){
            System.out.println("Both are equal");
        }else{
            System.out.println("Both are not equal");
        }
        }
}
