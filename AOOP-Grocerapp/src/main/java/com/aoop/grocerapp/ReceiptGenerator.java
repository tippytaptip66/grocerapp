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
import com.aoop.grocerapp.Item;
import com.aoop.grocerapp.SalesSummary;
import com.aoop.grocerapp.Transaction;
import java.time.format.DateTimeFormatter;

public class ReceiptGenerator {
    
    // this class handles recepit for user
    
    public static String generateReceipt(Transaction transaction) {
        StringBuilder receipt = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        receipt.append("=======================================\n");
        receipt.append("           GROCERAPP STORE            \n");
        receipt.append("      123 Main St, Calamba, Laguna      \n");
        receipt.append("        Tel: (09) 1234-5678          \n");
        receipt.append("=======================================\n\n");
        
        receipt.append("Date: ").append(transaction.getTransactionDate().format(formatter)).append("\n");
        receipt.append("Cashier: ").append(transaction.getUser().getCashierName()).append("\n");
        receipt.append("Transaction #: ").append(transaction.getTransactionId()).append("\n");
        receipt.append("Customer Type: ").append(transaction.getCustomerType()).append("\n\n");
        
        receipt.append("---------------------------------------\n");
        receipt.append("ITEMS:\n");
        receipt.append("---------------------------------------\n");
        
        for (Item item : transaction.getItems()) {
            // Item name and quantity
            receipt.append(String.format("%-20s x%d\n", item.getName(), item.getQuantity()));
            // Price breakdown for clarity
            receipt.append(String.format("  ₱ %.2f x %d = ₱ %.2f\n", 
                item.getPrice(), item.getQuantity(), item.getLineTotal()));
        }
        
        receipt.append("---------------------------------------\n\n");
        receipt.append(String.format("Subtotal:        ₱ %,10.2f\n", transaction.getSubtotal()));
        // Apply conditional display logic for SENIOR/PWD (discount/VAT waiver)
        if (transaction.getCustomerType().equals("SENIOR") || transaction.getCustomerType().equals("PWD")) {
            receipt.append(String.format("Discount (15%%):  -₱%,10.2f\n", transaction.getDiscountAmount()));
            receipt.append("VAT (Waived):           ₱ 0.00\n");
        } else {
            // Regular VAT calculation display
            receipt.append(String.format("VAT (12%%):       ₱%,10.2f\n", transaction.getVatAmount()));
        }
        
        receipt.append("---------------------------------------\n");
        receipt.append(String.format("TOTAL:           ₱%,10.2f\n", transaction.getTotalAmount()));
        receipt.append(String.format("Payment:         ₱%,10.2f\n", transaction.getPaymentReceived()));
        receipt.append(String.format("Change:          ₱%,10.2f\n", transaction.getChangeAmount()));
        receipt.append("=======================================\n");
        receipt.append("     Thank you for shopping with us!   \n");
        receipt.append("=======================================\n");
        
        return receipt.toString();
    }
    
    public static String generateSalesSummary(SalesSummary summary) {
        StringBuilder summaryText = new StringBuilder();
        
        summaryText.append("=======================================\n");
        summaryText.append("         SALES SUMMARY REPORT         \n");
        summaryText.append("=======================================\n\n");
        
        summaryText.append("Cashier: ").append(summary.getCashierName()).append("\n");
        summaryText.append("Date: ").append(java.time.LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\n\n");
        
        summaryText.append("---------------------------------------\n");
        summaryText.append(String.format("Total Orders:         %d\n", summary.getTotalOrders()));
        summaryText.append(String.format("Total Subtotal:   ₱ %,10.2f\n", summary.getTotalSubtotal()));
        summaryText.append(String.format("Total VAT:        ₱ %,10.2f\n", summary.getTotalVat()));
        summaryText.append(String.format("Total Discounts:  ₱ %,10.2f\n", summary.getTotalDiscounts()));
        summaryText.append("---------------------------------------\n");
        summaryText.append(String.format("TOTAL SALES:      ₱ %,10.2f\n", summary.getTotalSales()));
        summaryText.append("=======================================\n");
        
        return summaryText.toString();
    }
}