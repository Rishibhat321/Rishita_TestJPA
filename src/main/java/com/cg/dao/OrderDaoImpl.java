package com.cg.dao;

import com.cg.entity.Order;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class OrderDaoImpl implements OrderDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("abes");

    @Override
    public void addOrder(Order order) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.persist(order);
        tx.commit();

        em.close();
    }

    @Override
    public Order viewOrderById(int orderId) {

        EntityManager em = emf.createEntityManager();
        Order order = em.find(Order.class, orderId);
        em.close();

        return order;
    }

    @Override
    public List<Order> viewOrdersByCustomerName(String custName) {

        EntityManager em = emf.createEntityManager();

        TypedQuery<Order> query = em.createQuery(
                "select o from Order o where o.customer.customerName=:name",
                Order.class);

        query.setParameter("name", custName);

        List<Order> list = query.getResultList();
        em.close();

        return list;
    }
}