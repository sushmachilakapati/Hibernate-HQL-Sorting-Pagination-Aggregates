package com.inventory;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLPagination {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("FROM Product", Product.class);

        // First 3 records
        q.setFirstResult(0);
        q.setMaxResults(3);

        List<Product> list = q.list();

        System.out.println("First 3 Products:");
        for(Product p : list) {
            System.out.println(p);
        }

        // Next 3 records
        q.setFirstResult(3);
        q.setMaxResults(3);

        List<Product> list2 = q.list();

        System.out.println("\nNext 3 Products:");
        for(Product p : list2) {
            System.out.println(p);
        }

        session.close();
    }
}