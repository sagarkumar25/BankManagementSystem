package com.bms.crud;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Customer {
	Scanner sc=new Scanner(System.in);
	public void insert() {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("hibernate");
		EntityManager em =emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
        Customer c = new Customer();

        System.out.print("Enter Name");
        c.setName(sc.nextLine());

        System.out.print("Enter Address");
        c.setAddress(sc.nextLine());

        System.out.print("Enter Phone number");
        c.setPhone(sc.nextLine());
        et.begin();
        em.persist(c);
        et.commit();

        System.out.println("Customer Saved Successfully!");

        em.close();
        emf.close();
	}
}
