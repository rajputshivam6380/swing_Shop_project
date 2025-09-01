package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.MODEL.CustomerModel;
import com.MODEL.SalesManModel;
import com.util.DBUtil;

public class SalesMan_Dao {

//	private final String URL="jdbc:mysql://localhost:3306/shopproject";
//	private final String USER="root";
//	private final String PASS="sraj@24131918";
//	
//
//	
//	private Connection getConnection() throws SQLException {
//		return DriverManager.getConnection(URL, USER, PASS);
//	}
	Connection con=DBUtil.getConnection();
	public void addSalesMan(SalesManModel salesMan) throws SQLException {
	String sql="Insert into salesman(SalesMan_Name ,Ecperience, SalesMan_MobileNumber ) values(?,?,?)";
	Connection con=DBUtil.getConnection();
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setString(1, salesMan.getName());
	ps.setInt(2, salesMan.getExperience());
	ps.setString(3, salesMan.getSalesMan_MobileNumber());
	ps.executeUpdate();
	
	}
	public void updateSalesMan(SalesManModel salesMan) throws SQLException {
		String sql="update salesMan set SalesMan_Name=?, Ecperience =?,SalesMan_MobileNumber =? where salesMan_Id=?";
		PreparedStatement ps=con.prepareStatement(sql);
		
	}
	public void deleteSalesMan(int id) throws SQLException {
		String sql="delete from salesMan where salesMan_Id=?";
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setInt(1,id);
		ps.executeUpdate();
		
		
	}
	public List<SalesManModel>getAllSalesMan() //throws SQLException{
	{	
		
		List<SalesManModel>list=new ArrayList<>();
		String sql="select * from salesman";
		try {
		
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(sql);
		
		while(rs.next()) {
			
			
			list.add(new SalesManModel(
	                rs.getInt("SalesMan_id"),
	                rs.getString("SalesMan_Name"),
	              
	                rs.getInt("Ecperience"),
	               rs.getString("SalesMan_MobileNumber")
	            ));
		}
		}catch(SQLException e) {
			System.out.println("Error he bhaii"+e.getMessage());
		}
		return list;
		
	}
	
}
