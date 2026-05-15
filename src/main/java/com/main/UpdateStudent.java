package com.main;

import com.entity.Student;
import com.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class UpdateStudent {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Student student =
                session.get(Student.class, 3);

        if(student != null) {

            student.setName("Rahulllllllllllllllll");

            session.merge(student);

            System.out.println("Student Updated");
        }

        tx.commit();

        session.close();
    }
}