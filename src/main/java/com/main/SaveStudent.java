package com.main;

import com.entity.Student;
import com.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class SaveStudent {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Student student =
                new Student("Rahul", 24);

        session.persist(student);

        tx.commit();

        System.out.println("Student Saved");

        session.close();
    }
}