package org.atuluttam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        SessionFactory sessionFactory = HibernateUtil.getSf();
        //Insert a record in the database
        Session s1  = sessionFactory.openSession();
        Transaction t1 = s1.beginTransaction();
        Employee e = new Employee();
        e.setEmail("abc@gmail.com");
        e.setName("ABC");
        s1.persist(e);
        t1.commit();
        s1.close();

        //Insert a record in the database
        Session s2 = sessionFactory.openSession();
        Transaction t2 = s2.beginTransaction();
        Employee e2 = new Employee("emp2", "emp2@gmail.com");
        s2.persist(e2);
        t2.commit();
        s2.close();

        //Fetch one record from DB
        Session s3 = sessionFactory.openSession();
        Employee returnEMP = s3.get(Employee.class, 1);
        System.out.println(returnEMP);
        s3.close();

        //Fetch all records from DB
        Session s4 = sessionFactory.openSession();
        Query q =  s4.createQuery("from Employee");
        List<Employee> empList = q.list();
        for(Employee emp : empList)
        {
            System.out.println(emp);
        }
        s4.close();

        //Update a record in DB
        Session s5 = sessionFactory.openSession();
        Transaction t5 = s5.beginTransaction();
        Employee empToUpdate = s5.get(Employee.class, 1);
        empToUpdate.setEmail("new@gmail.com");
        s5.merge(empToUpdate);
        t5.commit();
        s5.close();

        //Delete emp object from DB
        Session s6 = sessionFactory.openSession();
        Transaction t6 = s6.beginTransaction();
        Employee empToDelete = s6.get(Employee.class, 2);
        s6.remove(empToDelete);
        t6.commit();
        s6.close();


        //Fetch all records from DB
        Session s7 = sessionFactory.openSession();
        Query q1 =  s7.createQuery("from Employee");
        List<Employee> empList1 = q1.list();
        for(Employee emp : empList1)
        {
            System.out.println(emp);
        }
        s7.close();

        HibernateUtil.shutdown();

    }
}