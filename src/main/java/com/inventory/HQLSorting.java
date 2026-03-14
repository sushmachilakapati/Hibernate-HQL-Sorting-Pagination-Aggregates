package com.inventory;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLSorting {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // Sorting by price ASC
        Query<Product> q = session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);
        List<Product> list = q.list();

        System.out.println("Price Ascending:");
        for(Product p : list) {
            System.out.println(p);
        }

        // Sorting by price DESC
        Query<Product> q2 = session.createQuery("FROM Product p ORDER BY p.price DESC", Product.class);
        List<Product> list2 = q2.list();

        System.out.println("\nPrice Descending:");
        for(Product p : list2) {
            System.out.println(p);
        }

        // Sorting by quantity highest first
        Query<Product> q3 = session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class);
        List<Product> list3 = q3.list();

        System.out.println("\nQuantity Highest First:");
        for(Product p : list3) {
            System.out.println(p);
        }

        session.close();
    }
}