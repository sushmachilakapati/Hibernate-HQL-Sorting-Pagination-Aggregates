package com.inventory;

import java.util.List;
import org.hibernate.Session;

public class HQLAggregates {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // a) Count total number of products
        Long totalProducts = (Long) session.createQuery(
                "SELECT COUNT(*) FROM Product").uniqueResult();

        System.out.println("Total Products: " + totalProducts);

        // b) Count products where quantity > 0
        Long availableProducts = (Long) session.createQuery(
                "SELECT COUNT(*) FROM Product WHERE quantity > 0").uniqueResult();

        System.out.println("Products with quantity > 0: " + availableProducts);

        // c) Count products grouped by description
        List<Object[]> list = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description")
                .list();

        System.out.println("\nProducts grouped by description:");
        for(Object[] row : list) {
            System.out.println(row[0] + " : " + row[1]);
        }

        // d) Find minimum and maximum price
        Object[] priceResult = (Object[]) session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product")
                .uniqueResult();

        System.out.println("\nMinimum Price: " + priceResult[0]);
        System.out.println("Maximum Price: " + priceResult[1]);

        session.close();
    }
}