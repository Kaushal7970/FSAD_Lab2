package Kaushal.CSE;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Kaushal1.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // ===== DELETE OPERATION =====
        Kaushal1 p = session.get(Kaushal1.class, 10); // existing ID

        if (p != null) {
            session.delete(p);
            System.out.println("Product Deleted Successfully");
        }

        tx.commit();
        session.close();
        factory.close();
    }
}
