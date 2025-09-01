package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.MODEL.CustomerModel;
import com.MODEL.ProductModel;
import com.util.DBUtil;

public class Product_Dao {

	Connection con=DBUtil.getConnection();
	
	public void addProduct(ProductModel product) throws SQLException {
		String sql="Insert into product(Product_Name,Price,stock)values(?,?,?)";
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setString(1, product.getProduct_Name());
		ps.setDouble(2, product.getPrice());
		ps.setInt(3, product.getStock());
		ps.executeUpdate();
		
		
	}
	
	
	public void updateProduct(ProductModel product) throws SQLException {
		String sql="Update product set Product_Name=?,price=?,stock=? where Product_id=?";
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setString(1, product.getProduct_Name());
		ps.setDouble(2, product.getPrice());
		ps.setInt(3, product.getStock());
		ps.setInt(4, product.getProduct_Id());
		ps.executeUpdate();
	}
	
	public void deleteProduct(int id) throws SQLException {
		String sql="delete from product where product_Id=?";
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setInt(1,id);
		ps.executeUpdate();
		
		
	}
	public List<ProductModel>getAllProduct() throws SQLException{
		List<ProductModel>list=new ArrayList<>();
		String sql="select * from product";
		//Connection con=getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(sql);
		
		while(rs.next()) {
			
			
			list.add(new ProductModel(
	                rs.getInt("Product_Id"),
	                rs.getString("Product_Name"),
	                rs.getDouble("Price"),
	               
	                
	                rs.getInt("stock")
	            ));
		}
		return list;
	}
		public ProductModel getProductById(int id) throws SQLException {
		    String sql = "SELECT * FROM product WHERE product_id = ?";
		    PreparedStatement ps = con.prepareStatement(sql);
		    ps.setInt(1, id);
		    ResultSet rs = ps.executeQuery();

		    if (rs.next()) {
		        return new ProductModel(
		            rs.getInt("Product_Id"),
		            rs.getString("Product_Name"),
		            rs.getDouble("Price"),
		            rs.getInt("stock")
		        );
		    }

		    return null;
		}

		
	}

