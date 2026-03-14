package com.inventory;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLLikeQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // Names starting with letter 'M'
        Query<Product> q1 = session.createQuery(
                "FROM Product WHERE name LIKE 'M%'", Product.class);

        List<Product> list1 = q1.list();
        System.out.println("Names starting with M:");
        for(Product p : list1) {
            System.out.println(p);
        }

        // Names ending with 'p'
        Query<Product> q2 = session.createQuery(
                "FROM Product WHERE name LIKE '%p'", Product.class);

        List<Product> list2 = q2.list();
        System.out.println("\nNames ending with p:");
        for(Product p : list2) {
            System.out.println(p);
        }

        // Names containing 'oo'
        Query<Product> q3 = session.createQuery(
                "FROM Product WHERE name LIKE '%oo%'", Product.class);

        List<Product> list3 = q3.list();
        System.out.println("\nNames containing 'oo':");
        for(Product p : list3) {
            System.out.println(p);
        }

        // Names with exact length 5
        Query<Product> q4 = session.createQuery(
                "FROM Product WHERE length(name)=5", Product.class);

        List<Product> list4 = q4.list();
        System.out.println("\nNames with length 5:");
        for(Product p : list4) {
            System.out.println(p);
        }

        session.close();
    }
}