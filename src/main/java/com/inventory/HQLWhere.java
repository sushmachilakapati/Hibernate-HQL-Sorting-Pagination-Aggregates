package com.inventory;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class HQLWhere {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product WHERE price BETWEEN 1000 AND 30000",
                Product.class);

        List<Product> list = q.list();

        System.out.println("Products within price range:");

        for(Product p : list) {
            System.out.println(p);
        }

        session.close();
    }
}