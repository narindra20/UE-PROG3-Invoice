package org.example;

import java.math.BigDecimal;

public class InvoiceTaxSummary {

    private int invoiceId;
    private BigDecimal totalHT;
    private BigDecimal totalTVA;
    private BigDecimal totalTTC;

    public InvoiceTaxSummary(int invoiceId, BigDecimal totalHT, BigDecimal totalTVA, BigDecimal totalTTC) {
        this.invoiceId = invoiceId;
        this.totalHT = totalHT;
        this.totalTVA = totalTVA;
        this.totalTTC = totalTTC;
    }

    public int getInvoiceId() { return invoiceId; }
    public BigDecimal getTotalHT() { return totalHT; }
    public BigDecimal getTotalTVA() { return totalTVA; }
    public BigDecimal getTotalTTC() { return totalTTC; }

    @Override
    public String toString() {
        return invoiceId + " | HT " + totalHT + " | TVA " + totalTVA + " | TTC " + totalTTC;
    }
}
