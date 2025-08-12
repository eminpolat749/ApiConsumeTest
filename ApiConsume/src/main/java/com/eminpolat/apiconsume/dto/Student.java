package com.eminpolat.apiconsume.dto;


public class Student {
    private int rollNo;
    private String name;
    private float percentage;
    private String branch;

    public Student() {
    }

    public Student(int rollNo, String name, float percentage, String branch) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
        this.branch = branch;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }
}