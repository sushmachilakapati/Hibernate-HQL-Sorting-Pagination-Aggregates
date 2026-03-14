package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class InsertProducts {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 50000, 5));
        session.save(new Product("Mobile", "Electronics", 20000, 10));
        session.save(new Product("Shoes", "Fashion", 3000, 15));
        session.save(new Product("Watch", "Fashion", 7000, 7));
        session.save(new Product("Book", "Education", 500, 20));
        session.save(new Product("Tablet", "Electronics", 25000, 6));
        session.save(new Product("Bag", "Accessories", 1500, 12));

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully");
    }
}