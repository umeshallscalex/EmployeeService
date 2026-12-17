package com.example.demo.Java8features;

import java.io.Serializable;

public class Emp implements Serializable,Cloneable {
    int empId;
    String empName;
    String dptname;

    @Override
    public String toString() {
        return "Emp{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", dptname='" + dptname + '\'' +
                '}';
    }

    public void setDptname(String dptname) {
        this.dptname = dptname;
    }

    public String getDptname() {
        return dptname;
    }

    public int getEmpId() {
        return empId;
    }
    public Emp() {
    }
    public Emp(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    public Emp(int empId, String empName,String deptname) {
        this.empId = empId;
        this.empName = empName;
        this.dptname=deptname;
    }

    @Override
    public Object clone() throws CloneNotSupportedException
    {
       return  super.clone();
    }
    public String getEmpName() {
        return empName;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }
}
