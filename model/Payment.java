package model;

import java.util.Date;

public class Payment implements java.io.Serializable {
    private int id;
    private double amount;
    private Date paymentDate;

    public Payment(int id, double amount, Date paymentDate) {
        this.id = id;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public void processPayment() {
    }

    public int getId() { return id; }
    public double getAmount() { return amount; }
    public Date getPaymentDate() { return paymentDate; }
    public void setId(int id) { this.id = id; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setPaymentDate(Date paymentDate) { this.paymentDate = paymentDate; }
} 