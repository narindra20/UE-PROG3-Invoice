package org.example;

import java.math.BigDecimal;

public class InvoiceTotal {

    private int id;
    private String customerName;
    private String status;
    private BigDecimal total;

    public InvoiceTotal(int id, String customerName, BigDecimal total) {
        this.id = id;
        this.customerName = customerName;
        this.total = total;
    }


    public InvoiceTotal(int id, String customerName, String status, BigDecimal total) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.total = total;
    }

    @Override
    public String toString() {
        if (status == null) {
            return id + " | " + customerName + " | " + total;
        }
        return id + " | " + customerName + " | " + status + " | " + total;
    }
}
