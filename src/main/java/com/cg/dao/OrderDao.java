package com.cg.dao;

import com.cg.entity.Order;
import java.util.List;

public interface OrderDao {

    void addOrder(Order order);

    Order viewOrderById(int orderId);

    List<Order> viewOrdersByCustomerName(String custName);
    
}