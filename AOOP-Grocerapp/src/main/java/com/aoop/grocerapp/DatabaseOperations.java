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
import java.sql.*;

public class DatabaseOperations {
    
    // User operations
    public static User loginUser(String cashierName) throws SQLException {
        if (cashierName == null || cashierName.trim().isEmpty()) {
            throw new IllegalArgumentException("Cashier name cannot be empty");
        }
        
        String query = "INSERT INTO users (cashier_name) VALUES (?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, cashierName.trim());
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int userId = rs.getInt(1);
                return new User(userId, cashierName.trim());
            }
        }
        throw new SQLException("Failed to create user session");
    }
    
    // Save transaction
    public static void saveTransaction(Transaction transaction) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();
            conn.setAutoCommit(false);
            
            // Insert transaction
            String transQuery = "INSERT INTO transactions (user_id, cashier_name, subtotal, vat_amount, " +
                              "discount_amount, total_amount, payment_received, change_amount, customer_type) " +
                              "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            int transactionId;
            try (PreparedStatement pstmt = conn.prepareStatement(transQuery, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, transaction.getUser().getUserId());
                pstmt.setString(2, transaction.getUser().getCashierName());
                pstmt.setDouble(3, transaction.getSubtotal());
                pstmt.setDouble(4, transaction.getVatAmount());
                pstmt.setDouble(5, transaction.getDiscountAmount());
                pstmt.setDouble(6, transaction.getTotalAmount());
                pstmt.setDouble(7, transaction.getPaymentReceived());
                pstmt.setDouble(8, transaction.getChangeAmount());
                pstmt.setString(9, transaction.getCustomerType());
                pstmt.executeUpdate();
                
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    transactionId = rs.getInt(1);
                    transaction.setTransactionId(transactionId);
                } else {
                    throw new SQLException("Failed to get transaction ID");
                }
            }
            
            // Insert transaction items
            String itemQuery = "INSERT INTO transaction_items (transaction_id, item_name, item_price, quantity, line_total) " +
                             "VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(itemQuery)) {
                for (Item item : transaction.getItems()) {
                    pstmt.setInt(1, transactionId);
                    pstmt.setString(2, item.getName());
                    pstmt.setDouble(3, item.getPrice());
                    pstmt.setInt(4, item.getQuantity());
                    pstmt.setDouble(5, item.getLineTotal());
                    pstmt.addBatch();
                }
                pstmt.executeBatch();
            }
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
    
    // Generate sales summary on logout
    public static SalesSummary generateSalesSummary(User user) throws SQLException {
        SalesSummary summary = new SalesSummary(user.getCashierName());
        // Insert a new user/session and request the auto-generated primary key (userId)
        String query = "SELECT COUNT(*) as total_orders, " +
                      "SUM(subtotal) as total_subtotal, " +
                      "SUM(vat_amount) as total_vat, " +
                      "SUM(discount_amount) as total_discounts, " +
                      "SUM(total_amount) as total_sales " +
                      "FROM transactions WHERE user_id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, user.getUserId());
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                summary.setTotalOrders(rs.getInt("total_orders"));
                summary.setTotalSubtotal(rs.getDouble("total_subtotal"));
                summary.setTotalVat(rs.getDouble("total_vat"));
                summary.setTotalDiscounts(rs.getDouble("total_discounts"));
                summary.setTotalSales(rs.getDouble("total_sales"));
            }
        }
        
        // Save summary to database
        saveSalesSummary(user, summary);
        
        return summary;
    }
    
    private static void saveSalesSummary(User user, SalesSummary summary) throws SQLException {
        String query = "INSERT INTO sales_summary (user_id, cashier_name, session_date, total_orders, " +
                      "total_subtotal, total_vat, total_discounts, total_sales) " +
                      "VALUES (?, ?, CURDATE(), ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
                // ...
     // Retrieve the generated userId to create the User object
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, user.getUserId());
            pstmt.setString(2, user.getCashierName());
            pstmt.setInt(3, summary.getTotalOrders());
            pstmt.setDouble(4, summary.getTotalSubtotal());
            pstmt.setDouble(5, summary.getTotalVat());
            pstmt.setDouble(6, summary.getTotalDiscounts());
            pstmt.setDouble(7, summary.getTotalSales());
            pstmt.executeUpdate();
        }
    }
}