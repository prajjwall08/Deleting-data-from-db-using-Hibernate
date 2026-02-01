package com.kodnest.DeleteDataUsingHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        
        SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session ss = sf.openSession();
        
        Transaction tr = ss.beginTransaction();
        System.out.println("Enter id to delete");
        Student ref = ss.get(Student.class, sc.nextInt());
        
        if (ref != null) {
        	ss.remove(ref);
        	System.out.println("Student deleted");
        } else {
        	System.out.println("Student not found");
        }
        tr.commit();
        ss.close();
        sf.close();
    }
}
