package com.SERVICE;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.DAO.BillDAO;
import com.MODEL.BillModel;
import com.util.DBUtil;

public class BillService {

    public boolean generateBill(int customerId, int productId, int quantity) {
        BillModel bill = new BillModel();
        bill.setCustomerId(customerId);
        bill.setProductId(productId);
        bill.setQuantity(quantity);

        BillDAO dao = new BillDAO();
        boolean success = dao.generateBill(bill);

        return success; // UI will handle the display message
    }

    public boolean updateBill(int billNo, int newQty, double newPrice) throws SQLException {
        BillDAO dao = new BillDAO();
        return dao.updateBill(billNo, newQty, newPrice);
    }

    public boolean deleteBill(int billNo) throws SQLException {
        Connection con = DBUtil.getConnection();
        String sql = "DELETE FROM bill WHERE bill_Number=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, billNo);
        int rows = ps.executeUpdate();
        return rows > 0;
    }
}
