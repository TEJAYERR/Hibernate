package com.hibernate.util;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Column(nullable = false)
    private String name;
    @Id
    private String rollNo;
    private long mobileNumber;
    private String mail;

    public Student(){}

    public Student(String name, String rollNo, long mobileNumber, String mail) {
        this.mail = mail;
        this.mobileNumber = mobileNumber;
        this.rollNo = rollNo;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    @Override
    public String toString(){
        return this.name + " - " + this.rollNo;
    }
}
