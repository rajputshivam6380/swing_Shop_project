package com.SERVICE;

import java.sql.SQLException;
import java.util.List;

import com.DAO.Customer_Dao;
import com.MODEL.CustomerModel;

public class Customer_Service {

    private Customer_Dao dao = new Customer_Dao();

    // Add a new customer (from GUI form data)
    public boolean addCustomer(CustomerModel customer) throws SQLException {
        dao.addCustomer(customer);
		return true;
    }

    // Get all customers (for JTable display)
    public List<CustomerModel> getAllCustomer() {
        try {
            return dao.getAllCustomer();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Delete customer by ID
    public boolean deleteCustomer(int id) {
        try {
            dao.deleteCustomer(id);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
