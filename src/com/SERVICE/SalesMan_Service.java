package com.SERVICE;

import java.sql.SQLException;
import java.util.List;

import com.DAO.SalesMan_Dao;
import com.MODEL.SalesManModel;

public class SalesMan_Service {
    
    private SalesMan_Dao dao = new SalesMan_Dao();
    
    public void addSalesMan(SalesManModel salesMan) {
        try {
            dao.addSalesMan(salesMan);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<SalesManModel> getAllSalesMan() {
        return dao.getAllSalesMan();
    }
    
    public void updateSalesMan(SalesManModel salesMan) {
        try {
            dao.updateSalesMan(salesMan);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteSalesMan(int id) {
        try {
            dao.deleteSalesMan(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
