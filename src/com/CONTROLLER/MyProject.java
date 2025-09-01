package com.CONTROLLER;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

import com.MODEL.*;
import com.SERVICE.*;

public class MyProject extends JFrame {

    private Customer_Service customerService;
    private Product_Service productService;
    private SalesMan_Service salesManService;
    private BillService billService;

    public MyProject() throws SQLException {
        customerService = new Customer_Service();
        productService = new Product_Service();
        salesManService = new SalesMan_Service();
        billService = new BillService();

        setTitle("Retail Store Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Customers", createCustomerPanel());
        tabs.add("Products", createProductPanel());
        tabs.add("Salesmen", createSalesmanPanel());
        tabs.add("Billing", createBillingPanel());

        add(tabs, BorderLayout.CENTER);
    }

    // ------------------ Customer Panel ------------------
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea output = new JTextArea();
        output.setEditable(false);

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField mobileField = new JTextField();
        JTextField salesmanIdField = new JTextField();

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Address:"));
        form.add(addressField);
        form.add(new JLabel("Mobile:"));
        form.add(mobileField);
        form.add(new JLabel("Salesman ID:"));
        form.add(salesmanIdField);

        JButton addBtn = new JButton("Add Customer");
        JButton viewBtn = new JButton("View Customers");
        JButton deleteBtn = new JButton("Delete Customer");

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    customerService.addCustomer(new CustomerModel(
                        nameField.getText(),
                        addressField.getText(),
                        mobileField.getText(),
                        Integer.parseInt(salesmanIdField.getText())
                    ));
                    output.setText("Customer added successfully.");
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        viewBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<CustomerModel> customers = customerService.getAllCustomer();
                    StringBuilder sb = new StringBuilder();
                    for (CustomerModel c : customers) {
                        sb.append(c.toString()).append("\n");
                    }
                    output.setText(sb.toString());
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = JOptionPane.showInputDialog("Enter Customer ID to delete:");
                if (id != null && !id.trim().isEmpty()) {
                    try {
                        customerService.deleteCustomer(Integer.parseInt(id));
                        output.setText("Customer deleted successfully.");
                    } catch (Exception ex) {
                        output.setText("Error: " + ex.getMessage());
                    }
                }
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(deleteBtn);

        panel.add(form, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);

        return panel;
    }

    // ------------------ Product Panel ------------------
    private JPanel createProductPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea output = new JTextArea();
        output.setEditable(false);

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField stockField = new JTextField();

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(new JLabel("Stock:"));
        form.add(stockField);

        JButton addBtn = new JButton("Add Product");
        JButton viewBtn = new JButton("View Products");
        JButton updateBtn = new JButton("Update Product");
        JButton deleteBtn = new JButton("Delete Product");

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    productService.addProduct(new ProductModel(
                        0,
                        nameField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(stockField.getText())
                    ));
                    output.setText("Product added successfully.");
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        viewBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<ProductModel> products = productService.getAllProduct();
                    StringBuilder sb = new StringBuilder();
                    for (ProductModel p : products) {
                        sb.append(p.toString()).append("\n");
                    }
                    output.setText(sb.toString());
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        updateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = JOptionPane.showInputDialog("Enter Product ID to update:");
                if (id != null && !id.trim().isEmpty()) {
                    try {
                        productService.updateProduct(new ProductModel(
                            Integer.parseInt(id),
                            nameField.getText(),
                            Double.parseDouble(priceField.getText()),
                            Integer.parseInt(stockField.getText())
                        ));
                        output.setText("Product updated successfully.");
                    } catch (Exception ex) {
                        output.setText("Error: " + ex.getMessage());
                    }
                }
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = JOptionPane.showInputDialog("Enter Product ID to delete:");
                if (id != null && !id.trim().isEmpty()) {
                    try {
                        productService.deleteProduct(Integer.parseInt(id));
                        output.setText("Product deleted successfully.");
                    } catch (Exception ex) {
                        output.setText("Error: " + ex.getMessage());
                    }
                }
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);

        panel.add(form, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);

        return panel;
    }

    // ------------------ Salesman Panel ------------------
    private JPanel createSalesmanPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea output = new JTextArea();
        output.setEditable(false);

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField nameField = new JTextField();
        JTextField expField = new JTextField();
        JTextField mobileField = new JTextField();

        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Experience:"));
        form.add(expField);
        form.add(new JLabel("Mobile:"));
        form.add(mobileField);

        JButton addBtn = new JButton("Add Salesman");
        JButton viewBtn = new JButton("View Salesmen");
        JButton deleteBtn = new JButton("Delete Salesman");

        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    salesManService.addSalesMan(new SalesManModel(
                        0,
                        nameField.getText(),
                        Integer.parseInt(expField.getText()),
                        mobileField.getText()
                    ));
                    output.setText("Salesman added successfully.");
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        viewBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<SalesManModel> salesmen = salesManService.getAllSalesMan();
                    StringBuilder sb = new StringBuilder();
                    for (SalesManModel s : salesmen) {
                        sb.append(s.toString()).append("\n");
                    }
                    output.setText(sb.toString());
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = JOptionPane.showInputDialog("Enter Salesman ID to delete:");
                if (id != null && !id.trim().isEmpty()) {
                    try {
                        salesManService.deleteSalesMan(Integer.parseInt(id));
                        output.setText("Salesman deleted successfully.");
                    } catch (Exception ex) {
                        output.setText("Error: " + ex.getMessage());
                    }
                }
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(deleteBtn);

        panel.add(form, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);

        return panel;
    }

    // ------------------ Billing Panel ------------------
 // ------------------ Billing Panel ------------------
    private JPanel createBillingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea output = new JTextArea();
        output.setEditable(false);

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField customerIdField = new JTextField();
        JTextField productIdField = new JTextField();
        JTextField quantityField = new JTextField();

        form.add(new JLabel("Customer ID:"));
        form.add(customerIdField);
        form.add(new JLabel("Product ID:"));
        form.add(productIdField);
        form.add(new JLabel("Quantity:"));
        form.add(quantityField);

        JButton generateBtn = new JButton("Generate Bill");
        JButton updateBtn = new JButton("Update Bill");
        JButton deleteBtn = new JButton("Delete Bill");

        // Generate Bill
        generateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int customerId = Integer.parseInt(customerIdField.getText());
                    int productId = Integer.parseInt(productIdField.getText());
                    int quantity = Integer.parseInt(quantityField.getText());

                    billService.generateBill(customerId, productId, quantity);
                    output.setText("Bill generated successfully.");
                } catch (Exception ex) {
                    output.setText("Error: " + ex.getMessage());
                }
            }
        });

        // Update Bill
        updateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = JOptionPane.showInputDialog("Enter Bill ID to update:");
                if (id != null && !id.trim().isEmpty()) {
                    try {
                        int billId = Integer.parseInt(id);
                        int customerId = Integer.parseInt(customerIdField.getText());
                        int productId = Integer.parseInt(productIdField.getText());
                        int quantity = Integer.parseInt(quantityField.getText());

                        billService.updateBill(billId, customerId, productId);
                        output.setText("Bill updated successfully.");
                    } catch (Exception ex) {
                        output.setText("Error: " + ex.getMessage());
                    }
                }
            }
        });

        // Delete Bill
        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = JOptionPane.showInputDialog("Enter Bill ID to delete:");
                if (id != null && !id.trim().isEmpty()) {
                    try {
                        billService.deleteBill(Integer.parseInt(id));
                        output.setText("Bill deleted successfully.");
                    } catch (Exception ex) {
                        output.setText("Error: " + ex.getMessage());
                    }
                }
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(generateBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);

        panel.add(form, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(output), BorderLayout.SOUTH);

        return panel;
    }
}