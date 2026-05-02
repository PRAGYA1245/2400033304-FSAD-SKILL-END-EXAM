package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // I. Insert Record
        Transaction tx = session.beginTransaction();

        Delivery d1 = new Delivery(1, "Order1", new Date(), "Delivered");
        Delivery d2 = new Delivery(2, "Order2", new Date(), "Pending");

        session.save(d1);
        session.save(d2);

        tx.commit();
        System.out.println("Records Inserted");

        // II. View All Records (HQL without WHERE)
        Query<Delivery> query = session.createQuery("from Delivery", Delivery.class);
        List<Delivery> list = query.getResultList();

        System.out.println("All Records:");
        for(Delivery d : list)
        {
            System.out.println(d.getId()+" "+d.getName()+" "+d.getStatus());
        }

        // III. Delete using HQL (Positional Parameter)
        Transaction tx2 = session.beginTransaction();

        @SuppressWarnings("rawtypes")
		Query deleteQuery = session.createQuery("delete from Delivery where id=?1");
        deleteQuery.setParameter(1, 2); // delete id=2

        int rows = deleteQuery.executeUpdate();
        System.out.println("Deleted Rows: " + rows);

        tx2.commit();

        session.close();
        sf.close();
    }
}