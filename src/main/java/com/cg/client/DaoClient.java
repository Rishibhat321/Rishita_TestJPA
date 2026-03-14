package com.cg.client;


import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.cg.dao.OrderDao;
import com.cg.dao.OrderDaoImpl;
import com.cg.entity.Customer;
import com.cg.entity.Order;


public class DaoClient {

    static OrderDao dao = new OrderDaoImpl();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        String opt = null;

        do {
            System.out.println("\n1-ADD, 2--VIEW BY ORDER ID, 3--VIEW BY CUSTOMER NAME");

            int mtype = scan.nextInt();
            processMenu(mtype);

            System.out.println("\nPress y to continue");
            opt = scan.next();

        } while (opt.equalsIgnoreCase("y"));
    }

    public static void processMenu(int mtype) {

        switch (mtype) {

        case 1:
            addOrder();
            break;

        case 2:
            viewOrderByOrderID();
            break;

        case 3:
            viewOrdersByCustName();
            break;

        default:
            System.out.println("Invalid option");
        }
    }

    public static void addOrder() {

        System.out.println("Enter Customer ID");
        int cid = scan.nextInt();

        System.out.println("Enter Order Date (yyyy-mm-dd)");
        String date = scan.next();

        System.out.println("Enter Order Amount");
        double amt = scan.nextDouble();

        Customer cust = new Customer();
        cust.setCustomerId(cid);

        Order order = new Order();
        order.setOrderDate(LocalDate.parse(date));
        order.setOrderAmt(amt);
        order.setCustomer(cust);

        dao.addOrder(order);

        System.out.println("Order Added Successfully");
    }

    public static void viewOrderByOrderID() {

        System.out.println("Enter Order ID");
        int oid = scan.nextInt();

        Order order = dao.viewOrderById(oid);

        if (order != null) {

            System.out.println("Order ID : " + order.getOrderId());
            System.out.println("Order Date : " + order.getOrderDate());
            System.out.println("Order Amount : " + order.getOrderAmt());
            System.out.println("Customer ID : " + order.getCustomer().getCustomerId());
        }
        else {
            System.out.println("Order not found");
        }
    }

    public static void viewOrdersByCustName() {

        System.out.println("Enter Customer Name");
        String name = scan.next();

        List<Order> list = dao.viewOrdersByCustomerName(name);

        if (list.isEmpty()) {
            System.out.println("No orders found");
        }
        else {

            for (Order o : list) {

                System.out.println("Order ID : " + o.getOrderId());
                System.out.println("Order Date : " + o.getOrderDate());
                System.out.println("Order ID : " + o.getOrderId());
                System.out.println("Order Amount: " + o.getOrderAmt());    
                System.out.println("Customer : " + o.getCustomer().getCustomerName());
                  
                        
            }
        }
    }
}