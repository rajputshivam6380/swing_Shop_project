package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.MODEL.CustomerModel;
import com.util.DBUtil;

public class Customer_Dao {

    public void addCustomer(CustomerModel customer) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBUtil.getConnection();
            String sql = "INSERT INTO customer(Customer_Name, Address, Customer_MobileNumber, salesMan_Id) VALUES (?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getCity());
            ps.setString(3, customer.getCustomerMobile());
            ps.setInt(4, customer.getSalesManId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Sales Man not Found");
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }

    public List<CustomerModel> getAllCustomer() throws SQLException {
        List<CustomerModel> list = new ArrayList<CustomerModel>();
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            con = DBUtil.getConnection();
            String sql = "SELECT * FROM customer";
            st = con.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new CustomerModel(
                    rs.getInt("Customer_Id"),
                    rs.getString("Customer_Name"),
                    rs.getString("address"),
                    rs.getString("Customer_MobileNumber"),
                    rs.getInt("salesman_id")
                ));
            }
        } finally {
            try { if (rs != null) rs.close(); if (st != null) st.close(); if (con != null) con.close(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
        return list;
    }

    public void updateCustomer(CustomerModel customer) throws SQLException {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBUtil.getConnection();
            String sql = "UPDATE customer SET Customer_Name=?, address=?, Customer_MobileNumber=?, salesMan_Id=? WHERE Customer_Id=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getCity());
            ps.setString(3, customer.getCustomerMobile());
            ps.setInt(4, customer.getSalesManId());
            ps.setInt(5, customer.getCustomerId());
            ps.executeUpdate();
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }

    public void deleteCustomer(int id) throws SQLException {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBUtil.getConnection();
            String sql = "DELETE FROM customer WHERE Customer_Id=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }
}
