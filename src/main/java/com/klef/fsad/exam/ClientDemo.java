package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        // Step 1: Initialize SessionFactory
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory sessionFactory = null;
        try {
            sessionFactory = configuration.buildSessionFactory();
            
            // I. Insert a new record into the database
            insertVehicle(sessionFactory);
            
            // II. Update fields such as Name or Status based on the ID
            // Assuming ID 1 was just generated, let's update it.
            // If the table was empty, the first inserted ID is 1.
            updateVehicle(sessionFactory, 1, "Updated Name", "Inactive");
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }

    private static void insertVehicle(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            Vehicle vehicle = new Vehicle("Toyota Camry", "A reliable family sedan", new Date(), "Active");
            session.save(vehicle);
            
            transaction.commit();
            System.out.println("Vehicle inserted successfully with ID: " + vehicle.getId());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    private static void updateVehicle(SessionFactory sessionFactory, int id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            // Retrieve the object by ID
            Vehicle vehicle = session.get(Vehicle.class, id);
            
            if (vehicle != null) {
                // Update fields
                System.out.println("Before Update: " + vehicle.toString());
                vehicle.setName(newName);
                vehicle.setStatus(newStatus);
                
                // Save changes
                session.update(vehicle);
                
                transaction.commit();
                System.out.println("Vehicle updated successfully.");
                System.out.println("After Update: " + vehicle.toString());
            } else {
                System.out.println("Vehicle with ID " + id + " not found.");
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
