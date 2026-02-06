package com.hibernate.dao;

import com.hibernate.util.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Scanner;

public class StudentDAO {

    public void addStudent(Session session, Scanner in){

        System.out.print("Enter the Student Name : ");
        String name = in.nextLine();

        System.out.print("Enter the Student Roll Number : ");
        String rollNo = in.nextLine();

        System.out.print("Enter the Student Mobile Number : ");
        long mobileNumber = in.nextLong();
        in.nextLine();

        System.out.print("Enter the Student mail : ");
        String mail = in.nextLine();

        try {
            Transaction transaction = session.beginTransaction();
            Student student = new Student(name, rollNo, mobileNumber, mail);
            session.persist(student);

            transaction.commit();
            System.out.println("Record added successfully!");
        } catch (Exception e) {
            System.out.println("Student is not added due to : ");
            e.printStackTrace();
        }
    }

    public Student deleteStudent(Session session, Scanner in){

        System.out.print("Enter the Student Roll Number to remove : ");
        String rollNo = in.nextLine();

        try {
            Transaction transaction = session.beginTransaction();
            Student student = session.find(Student.class, rollNo);
            session.remove(student);

            //        System.out.println(student);
            return student;
        } catch (Exception e) {
            System.out.println("cannot remove the student record!!");
            throw new RuntimeException(e);
        }
    }

    public void updateStudentName(Session session, Scanner in){

        System.out.println("Enter the student Roll Number to update Name : ");
        String rollNo = in.nextLine();

        Transaction transaction = null;

        try{
            transaction = session.beginTransaction();
            Student student = session.find(Student.class, rollNo);
            if(student == null){
                throw new Exception("No Record with the Roll Number specified!!");
            }
            System.out.print("Enter the new Name for the student : ");
            String newName = in.nextLine();
            student.setName(newName);

            transaction.commit();
            System.out.println("Update Successful");
        }
        catch (Exception e) {
            if(transaction != null)
                transaction.rollback();
            System.out.println("update unsuccessful");
            throw new RuntimeException(e);
        }
    }

    public Student retrieveRecord(Session session, Scanner in){

        System.out.print("Enter the Student Roll Number : ");
        String rollNo = in.nextLine();
        try{

            Transaction transaction = session.beginTransaction();

            Student student = session.find(Student.class, rollNo);

            transaction.commit();
            return student;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
