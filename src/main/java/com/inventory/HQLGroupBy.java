package com.inventory;

import java.util.List;
import org.hibernate.Session;

public class HQLGroupBy {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Object[]> list = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description")
                .list();

        System.out.println("Product count by description:");

        for(Object[] row : list) {
            System.out.println(row[0] + " : " + row[1]);
        }

        session.close();
    }
}