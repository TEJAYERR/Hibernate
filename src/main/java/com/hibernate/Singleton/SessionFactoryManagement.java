package com.hibernate.Singleton;

import com.hibernate.util.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionFactoryManagement {

    private static final SessionFactory sessionfactory = buildSessionFactory();

    private SessionFactoryManagement(){}

    private static SessionFactory buildSessionFactory(){
        return new Configuration()
                .configure("Configure.cfg.xml")
                .addAnnotatedClass(Student.class).buildSessionFactory();
    }

    public static SessionFactory getSessionFactory(){
        return sessionfactory;
    }

    public static void shutdown(){
        sessionfactory.close();
    }
}
