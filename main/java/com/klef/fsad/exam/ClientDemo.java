package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // ---------------- INSERT ----------------
        Transaction tx = session.beginTransaction();

        Project p = new Project();
        p.setName("AI Project");
        p.setDescription("Machine Learning System");
        p.setDate(new Date());
        p.setStatus("In Progress");
        p.setBudget(75000);

        session.save(p);
        tx.commit();

        System.out.println("Inserted ID: " + p.getId());

        // ---------------- FETCH ----------------
        Project fetched = session.get(Project.class, p.getId());

        if (fetched != null) {
            System.out.println("\n--- Project Details ---");
            System.out.println("ID: " + fetched.getId());
            System.out.println("Name: " + fetched.getName());
            System.out.println("Description: " + fetched.getDescription());
            System.out.println("Date: " + fetched.getDate());
            System.out.println("Status: " + fetched.getStatus());
            System.out.println("Budget: " + fetched.getBudget());
        } else {
            System.out.println("Project not found");
        }

        session.close();
        sf.close();
    }
}