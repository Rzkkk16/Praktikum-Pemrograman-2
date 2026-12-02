package com.example.module7.service;

import com.example.module7.dao.CustomerDao;
import com.example.module7.dao.impl.CustomerDaoImpl;
import com.example.module7.model.Customer;
import javafx.collections.ObservableList;

public class CustomerService {
    private final CustomerDao customerDao = new CustomerDaoImpl();

    public void addCustomer(Customer customer) {
        validateCustomer(customer);
        customerDao.addCustomer(customer);
    }

    public ObservableList<Customer> findAllCustomers() {
        return customerDao.findAllCustomers();
    }

    public void updateCustomer(Customer customer) {
        validateCustomer(customer);
        customerDao.updateCustomer(customer);
    }

    public void deleteCustomer(int customerId) {
        if (customerId <= 0) throw new IllegalArgumentException("Customer ID is invalid.");
        customerDao.deleteCustomer(customerId);
    }

    private void validateCustomer(Customer customer) {
        if (customer == null || customer.getName() == null || customer.getName().isBlank() ||
                customer.getEmail() == null || customer.getEmail().isBlank() ||
                customer.getPhone() == null || customer.getPhone().isBlank()) {
            throw new IllegalArgumentException("All customer fields must be filled.");
        }
        if (!customer.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
    }
}