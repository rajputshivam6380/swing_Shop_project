package com.MODEL;

import java.util.Date;

public class BillModel {
    private int billNumber;
    private int customerId;
    private int productId;
    private int quantity;
   // private double price;
    private double totalAmount;
    private Date billDate;
	public int getBillNumber() {
		return billNumber;
	}
	public void setBillNumber(int billNumber) {
		this.billNumber = billNumber;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
//	public double getPrice() {
//		return price;
//	}
//	public void setPrice(double price) {
//		this.price = price;
//	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Date getBillDate() {
		return billDate;
	}
	public void setBillDate(Date billDate) {
		this.billDate = billDate;
	}
	@Override
	public String toString() {
		return "BillModel [billNumber=" + billNumber + ", customerId=" + customerId + ", productId=" + productId
				+ ", quantity=" + quantity + ", price=, totalAmount=" + totalAmount + ", billDate="
				+ billDate + "]";
	}

    // Getters and Setters
   
    
}
