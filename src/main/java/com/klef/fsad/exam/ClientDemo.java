package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory factory = new Configuration().configure().buildSessionFactory();
Session session = factory.openSession();

Transaction tx = session.beginTransaction();

Booking b1 = new Booking("Nitish", new Date(), "Confirmed", 5000);
Booking b2 = new Booking("Rahul", new Date(), "Pending", 3000);

session.save(b1);
session.save(b2);

tx.commit();
System.out.println("Records Inserted Successfully!");

session.beginTransaction();

Query query = session.createQuery("from Booking");
List<Booking> list = query.list();

for (Booking b : list) {
System.out.println(b.getId() + " " + b.getName() + " " + b.getDate() + " " + b.getStatus() + " " + b.getAmount());
}

session.getTransaction().commit();

session.close();
factory.close();
}
}
