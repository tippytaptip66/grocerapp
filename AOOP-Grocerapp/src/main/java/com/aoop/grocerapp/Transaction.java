// This is to certify that this project is our work based on our personal,
// efforts in studying and applying the concepts we learned. We have
// constructed the functions, their respective algorithms, and
// corresponding code by ourself. The program was run, tested, and debugged
// by our efforts. We further certify that We have not copied in part or
// whole or otherwise plagiarized the work of other students and/or
// persons.
// <Elmer Bacoro>, CCC ID# <2024-00205>
// <Mark Cris Ubana>, CCC ID# <2024-01868>
// <Christian Pujalte>, CCC ID# <2024-01562>
// Last modified: November 29, 2025
// Acknowledgements: Oracle Java Documentation, MySQL Connector/J Library


package com.aoop.grocerapp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Transaction {
    private int transactionId;
    private User user;
    private List<Item> items;
    private String customerType; // REGULAR, SENIOR, PWD
    private double subtotal;
    private double vatAmount;
    private double discountAmount;
    private double totalAmount;
    private double paymentReceived;
    private double changeAmount;
    private LocalDateTime transactionDate;
    
    public Transaction(User user, String customerType) {
        this.user = user;
        this.customerType = customerType;
        this.items = new ArrayList<>();
        this.transactionDate = LocalDateTime.now();
    }
    
    public void addItem(Item item) {
        if (item.getQuantity() > 0) {
            items.add(item);
        }
    }
    
    public void calculateTotals() {
        subtotal = 0;
        
        // Calculate subtotal (base price without VAT)
        for (Item item : items) {
            // Remove VAT from price to get base price (price / 1.12)
            double basePrice = item.getPrice() / 1.12;
            subtotal += basePrice * item.getQuantity();
        }
        
        if (customerType.equals("SENIOR") || customerType.equals("PWD")) {
            // 15% discount on base price, VAT waived
            discountAmount = subtotal * 0.15;
            vatAmount = 0;
            totalAmount = subtotal - discountAmount;
        } else {
            // Regular customer: VAT included
            discountAmount = 0;
            vatAmount = subtotal * 0.12;
            totalAmount = subtotal + vatAmount;
        }
    }
    // for processing payments logic
    public boolean processPayment(double payment) {
        if (payment >= totalAmount) {
            this.paymentReceived = payment;
            this.changeAmount = payment - totalAmount;
            return true;
        }
        // change
        return false;
    }
    
    // Getters
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int id) { this.transactionId = id; }
    public User getUser() { return user; }
    public List<Item> getItems() { return items; }
    public String getCustomerType() { return customerType; }
    public double getSubtotal() { return subtotal; }
    public double getVatAmount() { return vatAmount; }
    public double getDiscountAmount() { return discountAmount; }
    public double getTotalAmount() { return totalAmount; }
    public double getPaymentReceived() { return paymentReceived; }
    public double getChangeAmount() { return changeAmount; }
    public LocalDateTime getTransactionDate() { return transactionDate; }
}