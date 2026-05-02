package com.klef.fsad.exam.hql_demo2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // INSERT
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery(1, "Parcel", "Delivered", new Date());
        session.save(d);

        System.out.println("Inserted");

        tx.commit();
        session.close();

        // DELETE using HQL positional parameter
        session = factory.openSession();
        tx = session.beginTransaction();

        Query query = session.createQuery("delete from Delivery where id = ?0");
        query.setParameter(0, 1);

        int result = query.executeUpdate();
        System.out.println("Deleted rows: " + result);

        tx.commit();
        session.close();

        factory.close();
    }
}