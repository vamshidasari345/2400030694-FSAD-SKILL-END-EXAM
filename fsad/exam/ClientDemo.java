1package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        try (SessionFactory sessionFactory = configuration.buildSessionFactory();
             Scanner scanner = new Scanner(System.in)) {
             
            while (true) {
                System.out.println("\n--- Library Management System ---");
                System.out.println("1. Insert a new Library Record");
                System.out.println("2. Delete a Library Record by ID");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                
                switch (choice) {
                    case 1:
                        insertRecord(sessionFactory, scanner);
                        break;
                    case 2:
                        deleteRecord(sessionFactory, scanner);
                        break;
                    case 3:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void insertRecord(SessionFactory sessionFactory, Scanner scanner) {
        System.out.println("\n--- Insert New Library Record ---");
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            
            Library library = new Library();
            
            System.out.print("Enter Name: ");
            library.setName(scanner.nextLine());
            
            System.out.print("Enter Description: ");
            library.setDescription(scanner.nextLine());
            
            library.setDate(new Date());
            
            System.out.print("Enter Status: ");
            library.setStatus(scanner.nextLine());
            
            session.persist(library);
            transaction.commit();
            
            System.out.println("Inserted successfully! Auto-generated ID: " + library.getId());
        }
    }

    private static void deleteRecord(SessionFactory sessionFactory, Scanner scanner) {
        System.out.print("\nEnter ID of the Library record to delete: ");
        Long id = scanner.nextLong();
        scanner.nextLine(); // consume newline
        
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            
            Library library = session.get(Library.class, id);
            if (library != null) {
                session.remove(library);
                System.out.println("Deleted record with ID: " + id + " successfully!");
            } else {
                System.out.println("Record with ID: " + id + " not found!");
            }
            
            transaction.commit();
        }
    }
}
