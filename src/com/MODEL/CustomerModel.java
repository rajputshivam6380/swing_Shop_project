package com.MODEL;

public class CustomerModel {
    private int customerId;
    private String customerName;
    private String city;
    private String customerMobile;
    private int salesManId;

    // Constructor with ID
    public CustomerModel(int customerId, String customerName, String city, String customerMobile, int salesManId) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.city = city;
        this.customerMobile = customerMobile;
        this.salesManId = salesManId;
    }

    // Constructor without ID (for inserting new customer)
    public CustomerModel(String customerName, String city, String customerMobile, int salesManId) {
        this.customerName = customerName;
        this.city = city;
        this.customerMobile = customerMobile;
        this.salesManId = salesManId;
    }

    // Getters and Setters
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public int getSalesManId() {
        return salesManId;
    }

    public void setSalesManId(int salesManId) {
        this.salesManId = salesManId;
    }

    // toString method
    @Override
    public String toString() {
        return "Customer ID: " + customerId +
               ", Name: " + customerName +
               ", City: " + city +
               ", Mobile: " + customerMobile +
               ", Salesman ID: " + salesManId;
    }
}
