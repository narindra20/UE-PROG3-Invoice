package org.example;

import java.math.BigDecimal;

public class InvoiceWeightedTurnover {

    private BigDecimal weightedTurnover;

    public InvoiceWeightedTurnover() {
        this.weightedTurnover = BigDecimal.ZERO;
    }

    public BigDecimal getWeightedTurnover() {
        return weightedTurnover;
    }

    public void setWeightedTurnover(BigDecimal weightedTurnover) {
        this.weightedTurnover = weightedTurnover;
    }
}
