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
    public class SalesSummary {
    private String cashierName;
    private int totalOrders;
    private double totalSubtotal;
    private double totalVat;
    private double totalDiscounts;
    private double totalSales;
    
    public SalesSummary(String cashierName) {
        this.cashierName = cashierName;
    }
    
    // Getters and setters
    public String getCashierName() { return cashierName; }
    public int getTotalOrders() { return totalOrders; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }
    public double getTotalSubtotal() { return totalSubtotal; }
    public void setTotalSubtotal(double totalSubtotal) { this.totalSubtotal = totalSubtotal; }
    public double getTotalVat() { return totalVat; }
    public void setTotalVat(double totalVat) { this.totalVat = totalVat; }
    public double getTotalDiscounts() { return totalDiscounts; }
    public void setTotalDiscounts(double totalDiscounts) { this.totalDiscounts = totalDiscounts; }
    public double getTotalSales() { return totalSales; }
    public void setTotalSales(double totalSales) { this.totalSales = totalSales; }
}