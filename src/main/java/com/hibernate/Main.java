package com.hibernate;

import com.hibernate.Singleton.SessionFactoryManagement;
import com.hibernate.dao.StudentDAO;
import com.hibernate.util.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SessionFactory sessionFactory = SessionFactoryManagement.getSessionFactory();

        Scanner in = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        try(Session session = sessionFactory.openSession()){
            dao.addStudent(session, in);
        }

        try(Session session = sessionFactory.openSession()){
            dao.updateStudentName(session, in);
        }

        SessionFactoryManagement.shutdown();
    }
}