package org.example;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataRetriever dataRetriever = new DataRetriever();

        // =========================
        // Q1 - Total par facture
        // =========================
        System.out.println("=== Q1 - Total par facture ===");
        List<InvoiceTotal> totals = dataRetriever.findInvoiceTotals();
        totals.forEach(System.out::println);

        // ==========================================
        // Q2 - Factures CONFIRMED et PAID uniquement
        // ==========================================
        System.out.println("\n=== Q2 - Confirmed & Paid ===");
        List<InvoiceTotal> confirmedAndPaid = dataRetriever.findConfirmedAndPaidInvoiceTotals();
        confirmedAndPaid.forEach(System.out::println);

        // ==========================================
        // Q3 - Totaux cumulés par statut
        // ==========================================
        System.out.println("\n=== Q3 - Total par statut ===");
        InvoiceStatusTotals totalsByStatus = dataRetriever.computeStatusTotals();
        System.out.println("total_paid = " + totalsByStatus.getTotalPaid());
        System.out.println("total_confirmed = " + totalsByStatus.getTotalConfirmed());
        System.out.println("total_draft = " + totalsByStatus.getTotalDraft());

        // ==========================================
        // Q4 - Chiffre d'affaires pondéré
        // ==========================================
        System.out.println("\n=== Q4 - Chiffre d'affaires pondéré ===");
        BigDecimal weightedTurnover = dataRetriever.computeWeightedTurnover();
        System.out.printf("Chiffre d'affaires pondéré = %.2f%n", weightedTurnover);

        System.out.println();
        // =========================
        // Q5-A : Totaux HT, TVA, TTC par facture
        // =========================
        System.out.println("=== Q5-A - Totaux HT, TVA, TTC par facture ===");
        List<InvoiceTaxSummary> taxSummaries = dataRetriever.findInvoiceTaxSummaries();
        taxSummaries.forEach(System.out::println);

        System.out.println();

        // =========================
        // Q5-B : Chiffre d’affaires TTC pondéré
        // =========================
        System.out.println("=== Q5-B - Chiffre d'affaires TTC pondéré ===");
        BigDecimal weightedTtc = dataRetriever.computeWeightedTurnoverTtc();
        System.out.printf("Chiffre d'affaires TTC pondéré = %.2f%n", weightedTtc);
    }
}
