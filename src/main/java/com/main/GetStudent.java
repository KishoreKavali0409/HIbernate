package com.main;

import com.entity.Student;
import com.util.HibernateUtil;
import org.hibernate.Session;

public class GetStudent {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Student student =
                session.get(Student.class, 1);

        System.out.println(student);

        session.close();
    }
}