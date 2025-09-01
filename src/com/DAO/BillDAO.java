package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.MODEL.BillModel;
import com.util.DBUtil;

public class BillDAO {

    public boolean generateBill(BillModel bill) {
        Connection con = DBUtil.getConnection();
        try {
            String priceQuery = "SELECT price, stock FROM product WHERE Product_Id = ?";
            PreparedStatement ps1 = con.prepareStatement(priceQuery);
            ps1.setInt(1, bill.getProductId());
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                double price = rs.getDouble("price");
                int stock = rs.getInt("stock");

                if (bill.getQuantity() > stock) {
                    System.out.println("Not enough stock available.");
                    return false;
                }

                double totalAmount = price * bill.getQuantity();
                bill.setTotalAmount(totalAmount);

                String insertQuery = "INSERT INTO bill(customer_Id, product_Id, quantity, total_amount) VALUES (?, ?, ?, ?)";
                PreparedStatement ps2 = con.prepareStatement(insertQuery);
                ps2.setInt(1, bill.getCustomerId());
                ps2.setInt(2, bill.getProductId());
                ps2.setInt(3, bill.getQuantity());
                ps2.setDouble(4, totalAmount);
                int result = ps2.executeUpdate();

                String updateStockQuery = "UPDATE product SET stock = stock - ? WHERE Product_Id = ?";
                PreparedStatement ps3 = con.prepareStatement(updateStockQuery);
                ps3.setInt(1, bill.getQuantity());
                ps3.setInt(2, bill.getProductId());
                ps3.executeUpdate();

                return result > 0;
            } else {
                System.out.println("Product not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateBill(int billNo, int quantity, double price) throws SQLException {
        Connection con = DBUtil.getConnection();
        double totalAmount = quantity * price;

        String sql = "UPDATE bill SET quantity = ?, total_amount = ? WHERE bill_number = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, quantity);
        ps.setDouble(2, totalAmount);
        ps.setInt(3, billNo);

        int rows = ps.executeUpdate();
        return rows > 0;
    }

    public boolean deleteBill(int billNo) throws SQLException {
        Connection con = DBUtil.getConnection();
        String sql = "DELETE FROM bill WHERE bill_number = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, billNo);
        int rows = ps.executeUpdate();
        return rows > 0;
    }

    // ✅ NEW METHOD for Viewing All Bills
    public List<BillModel> getAllBills() throws SQLException {
        List<BillModel> bills = new ArrayList<>();
        Connection con = DBUtil.getConnection();
        String sql = "SELECT * FROM bill";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            BillModel bill = new BillModel();
            bill.setBillNumber(rs.getInt("bill_number"));
            bill.setCustomerId(rs.getInt("customer_Id"));
            bill.setProductId(rs.getInt("product_Id"));
            bill.setQuantity(rs.getInt("quantity"));
            bill.setTotalAmount(rs.getDouble("total_amount"));
            bill.setBillDate(rs.getTimestamp("bill_date")); // if column exists
            bills.add(bill);
        }
        return bills;
    }
}
