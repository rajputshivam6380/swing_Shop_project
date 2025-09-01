package com.MODEL;

public class ProductModel {

	private int Product_Id;
	private String Product_Name;
	private double price;
	private int stock;
	public ProductModel(int product_Id, String product_Name, double price, int stock) {
		super();
		Product_Id = product_Id;
		Product_Name = product_Name;
		this.price = price;
		this.stock = stock;
	}
	public int getProduct_Id() {
		return Product_Id;
	}
	public void setProduct_Id(int product_Id) {
		Product_Id = product_Id;
	}
	public String getProduct_Name() {
		return Product_Name;
	}
	public void setProduct_Name(String product_Name) {
		Product_Name = product_Name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	@Override
	public String toString() {
	    return "\n PRODUCT DETAILS\n" +
	           "----------------------------\n" +
	           " Product ID    : " + Product_Id + "\n" +
	           " Name          : " + Product_Name + "\n" +
	           " Price         : ₹" + price + "\n" +
	           " Stock Left    : " + stock + " units\n" +
	           "----------------------------\n";
	}

	
	
	
}
