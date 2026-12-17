package com.example.demo.Java8features;

import com.example.demo.Student;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JavawaysObjectCreat {
    public static void main(String[] args) {
        Object value = 21;

        if (value instanceof Integer) {
            Integer number = (Integer) value;
            System.out.println(number);
        } else {
            System.out.println("Not an Integer");
        }
        //java 17 switch expression
        Object obj = null;
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            case null -> "Null value";
            default -> "Unknown type";

        };
        System.out.println(result);
        String filePath="D:\\test\\text.txt";
        try( ObjectOutputStream fout=new ObjectOutputStream(new FileOutputStream(filePath))) {
            Constructor<Emp> constructor = Emp.class.getDeclaredConstructor();
            Emp emp2=constructor.newInstance();
            System.out.println(emp2);
            Class c=Class.forName("com.example.demo.Java8features.Emp");
            Emp emp3=(Emp)c.newInstance();
            System.out.println(emp3);

            emp3.setEmpName("Umesh");
            fout.writeObject(emp3);

        } catch(Exception e)
        {

        }

        try (ObjectInputStream fin = new ObjectInputStream(new FileInputStream(filePath))) {
            Emp emp4 = (Emp) fin.readObject();
            System.out.println(emp4.getEmpName());
           Emp emp5=(Emp)emp4.clone();
           System.out.println(emp5.getEmpName());

            List<Emp> al=new ArrayList<Emp>();
            al.add(new Emp(3,"Sanvi","MCA"));
            al.add(new Emp(10,"Anu","MCA"));
            al.add(new Emp(7,"Madhuri","CSA"));

            List<String> empNames= al.stream().map(Emp::getEmpName).collect(Collectors.toList());
            System.out.println(empNames);
            System.out.println(empNames.stream().map(String::toUpperCase).collect(Collectors.toList()));
            Map<String,List<Emp>> map=al.stream().collect(Collectors.groupingBy(Emp::getDptname));
             map.forEach((dpt,employees)->{
                 System.out.println(dpt+"->"+employees);
             });
            Map<String,Long> map1=al.stream().map(Emp::getDptname).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            map1.forEach((dpt,employees)->{
                System.out.println(dpt+"->"+employees);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
