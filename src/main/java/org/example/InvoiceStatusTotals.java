package org.example;

import java.math.BigDecimal;

public class InvoiceStatusTotals {

    private BigDecimal totalPaid;
    private BigDecimal totalConfirmed;
    private BigDecimal totalDraft;

    public InvoiceStatusTotals() {
        this.totalPaid = BigDecimal.ZERO;
        this.totalConfirmed = BigDecimal.ZERO;
        this.totalDraft = BigDecimal.ZERO;
    }

    // Getters et Setters
    public BigDecimal getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(BigDecimal totalPaid) {
        this.totalPaid = totalPaid;
    }

    public BigDecimal getTotalConfirmed() {
        return totalConfirmed;
    }

    public void setTotalConfirmed(BigDecimal totalConfirmed) {
        this.totalConfirmed = totalConfirmed;
    }

    public BigDecimal getTotalDraft() {
        return totalDraft;
    }

    public void setTotalDraft(BigDecimal totalDraft) {
        this.totalDraft = totalDraft;
    }

    @Override
    public String toString() {
        return "total_paid = " + totalPaid +
                ", total_confirmed = " + totalConfirmed +
                ", total_draft = " + totalDraft;
    }
}
