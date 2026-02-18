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
    public class User {
    private int userId;
    private String cashierName;
    
    public User(int userId, String cashierName) {
        this.userId = userId;
        this.cashierName = cashierName;
    }
    
    public int getUserId() { return userId; }
    public String getCashierName() { return cashierName; }
}