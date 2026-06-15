package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomerManager {

    private final List<String> customers = new ArrayList<>();
    private final List<String> orders = new ArrayList<>();

    public void addCustomer(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name must not be null or blank.");
        }
        customers.add(customerName);
        System.out.println("Added customer: " + customerName);
    }

    public void addOrder(String order) {
        if (order == null || order.trim().isEmpty()) {
            throw new IllegalArgumentException("Order must not be null or blank.");
        }
        orders.add(order);
        System.out.println("Order added: " + order);
    }

    public void processOrdersFor(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name must not be null or blank.");
        }
        System.out.println("Processing orders for: " + customerName);
        for (String order : orders) {
            System.out.println("Processing order: " + order);
        }
    }

    public void generateReport() {
        printCustomerReport();
        printOrderReport();
    }

    private void printCustomerReport() {
        System.out.println("Customer Report");
        for (String customer : customers) {
            System.out.println("Customer: " + customer);
        }
    }

    private void printOrderReport() {
        System.out.println("Order Report");
        for (String order : orders) {
            System.out.println("Order: " + order);
        }
    }

    public List<String> getCustomers() {
        return Collections.unmodifiableList(customers);
    }

    public List<String> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    public static void main(String[] args) {
        CustomerManager manager = new CustomerManager();
        manager.addCustomer("John Doe");
        manager.addCustomer("Jane Smith");
        manager.addOrder("Order1");
        manager.addOrder("Order2");
        manager.processOrdersFor("John Doe");
        manager.generateReport();
    }
}
