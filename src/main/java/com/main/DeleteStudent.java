package com.main;

import com.entity.Student;
import com.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DeleteStudent {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Student student =
                session.get(Student.class, 1);

        if(student != null) {

            session.remove(student);

            System.out.println("Student Deleted");
        }

        tx.commit();

        session.close();
    }
}