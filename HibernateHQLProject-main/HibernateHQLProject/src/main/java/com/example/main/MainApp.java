package com.example.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class MainApp {

 public static void main(String[] args) {

  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();

  // Insert Products
  session.persist(new Product("Laptop","Electronics",75000,10));
  session.persist(new Product("Mouse","Electronics",500,50));
  session.persist(new Product("Keyboard","Electronics",1500,20));
  session.persist(new Product("Pen","Stationery",20,200));
  session.persist(new Product("Notebook","Stationery",100,100));
  session.persist(new Product("Headphones","Electronics",2500,15));

  tx.commit();

  // HQL Sorting by Price Asc
  Query<Product> q1=session.createQuery("FROM Product ORDER BY price ASC",Product.class);
  List<Product> list=q1.list();

  System.out.println("Price Ascending:");
  list.forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

  // Pagination
  Query<Product> q2=session.createQuery("FROM Product",Product.class);
  q2.setFirstResult(0);
  q2.setMaxResults(3);

  System.out.println("First 3 Products:");
  q2.list().forEach(p->System.out.println(p.getName()));

  // Count Products
  Query<Long> q3=session.createQuery("SELECT COUNT(*) FROM Product",Long.class);
  System.out.println("Total Products: "+q3.uniqueResult());

  // Price Range
  Query<Product> q4=session.createQuery(
    "FROM Product WHERE price BETWEEN :min AND :max",Product.class);

  q4.setParameter("min",100);
  q4.setParameter("max",5000);

  System.out.println("Products in Price Range:");
  q4.list().forEach(p->System.out.println(p.getName()));

  session.close();
 }
}