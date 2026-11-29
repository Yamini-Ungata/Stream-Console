package org.example;
class Student{
    private int id;
    private String name;
    private String branch;
    private double cgpa;
    private boolean placed;
    public Student(int no,String n,String b,double cg,boolean p){
        id=no;
        name=n;
        branch=b;
        cgpa=cg;
        placed=p;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getBranch(){
        return branch;
    }
    public double getCgpa(){
        return cgpa;
    }
    public boolean isPlaced(){
        return placed;
    }

}