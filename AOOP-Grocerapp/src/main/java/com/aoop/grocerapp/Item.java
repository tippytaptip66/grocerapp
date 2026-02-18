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
    public class Item {
    private String name;
    private double price;
    private int quantity;
    
    public Item(String name, double price) {
        this.name = name;
        this.price = price;
        this.quantity = 0;
    }
    
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getLineTotal() { return price * quantity; }
    
    public String getFormattedPrice() {
        return "₱  " + String.format("%.2f", price);
    }

    public String getFormattedLineTotal() {
        return "₱  " + String.format("%.2f", getLineTotal());
    }
}

    

