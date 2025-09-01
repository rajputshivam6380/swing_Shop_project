package com.SERVICE;

import java.sql.SQLException;
import java.util.List;

import com.DAO.Product_Dao;
import com.MODEL.ProductModel;

public class Product_Service {

    private Product_Dao dao = new Product_Dao();

    // Add product
    public void addProduct(ProductModel product) {
        try {
            dao.addProduct(product);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all products
    public List<ProductModel> getAllProduct() {
        try {
            return dao.getAllProduct();
        } catch (SQLException e) {
            e.printStackTrace();
            return java.util.Collections.emptyList(); // return empty list instead of null
        }
    }

    // Update product
    public void updateProduct(ProductModel update) {
        try {
            dao.updateProduct(update);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete product
    public void deleteProduct(int id) {
        try {
            dao.deleteProduct(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get product by ID
    public ProductModel getProductById(int id) {
        try {
            return dao.getProductById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
