package com.mainapp;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.model.Payment;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("1. Insert Record");
            System.out.println("2. Delete Record");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            Session session = sf.openSession();
            Transaction tx = session.beginTransaction();

            switch (choice) {
                case 1:
                    Payment p = new Payment();
                    System.out.print("Enter ID: ");
                    p.setId(sc.nextInt());
                    System.out.print("Enter Name: ");
                    p.setName(sc.next());
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    p.setDate(sc.next());
                    System.out.print("Enter Status: ");
                    p.setStatus(sc.next());
                    session.save(p);
                    tx.commit();
                    System.out.println("Record Inserted Successfully");
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    Query<?> queryDel = session.createQuery("delete from Payment where id = :pid");
                    queryDel.setParameter("pid", delId);
                    int resultDel = queryDel.executeUpdate();
                    tx.commit();
                    System.out.println(resultDel + " Record(s) Deleted");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    tx.rollback();
            }

            session.close();
        } while (choice != 2);

        sf.close();
        sc.close();
    }
}