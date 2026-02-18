package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class DataRetriever {

    // =========================
    // Q1 - Total par facture
    // =========================
    public List<InvoiceTotal> findInvoiceTotals() {

        List<InvoiceTotal> results = new ArrayList<>();

        String sql = """
            SELECT i.id,
                   i.customer_name,
                   SUM(il.quantity * il.unit_price) AS total
            FROM invoice i
            JOIN invoice_line il ON il.invoice_id = i.id
            GROUP BY i.id, i.customer_name
            ORDER BY i.id
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                results.add(new InvoiceTotal(
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        rs.getBigDecimal("total")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return results;
    }

    // ==========================================
    // Q2 - Factures CONFIRMED et PAID uniquement
    // ==========================================
    public List<InvoiceTotal> findConfirmedAndPaidInvoiceTotals() {

        List<InvoiceTotal> results = new ArrayList<>();

        String sql = """
            SELECT i.id,
                   i.customer_name,
                   i.status,
                   SUM(il.quantity * il.unit_price) AS total
            FROM invoice i
            JOIN invoice_line il ON il.invoice_id = i.id
            WHERE i.status IN ('CONFIRMED', 'PAID')
            GROUP BY i.id, i.customer_name, i.status
            ORDER BY i.id
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                results.add(new InvoiceTotal(
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        rs.getString("status"),
                        rs.getBigDecimal("total")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return results;
    }

    // ==========================================
    // Q3 - Totaux cumulés par statut
    // ==========================================
    public InvoiceStatusTotals computeStatusTotals() {
        InvoiceStatusTotals totals = new InvoiceStatusTotals();

        String sql = """
        SELECT
            SUM(CASE WHEN status = 'PAID' THEN quantity * unit_price ELSE 0 END) AS total_paid,
            SUM(CASE WHEN status = 'CONFIRMED' THEN quantity * unit_price ELSE 0 END) AS total_confirmed,
            SUM(CASE WHEN status = 'DRAFT' THEN quantity * unit_price ELSE 0 END) AS total_draft
        FROM invoice i
        JOIN invoice_line il ON il.invoice_id = i.id
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                totals.setTotalPaid(rs.getBigDecimal("total_paid"));
                totals.setTotalConfirmed(rs.getBigDecimal("total_confirmed"));
                totals.setTotalDraft(rs.getBigDecimal("total_draft"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return totals;
    }

    // ==========================================
    // Q4 - Chiffre d'affaires pondéré
    // ==========================================
    public BigDecimal computeWeightedTurnover() {
        String sql = """
        SELECT 
            SUM(
                CASE 
                    WHEN status = 'PAID' THEN quantity * unit_price * 1
                    WHEN status = 'CONFIRMED' THEN quantity * unit_price * 0.5
                    ELSE 0
                END
            ) AS weighted_turnover
        FROM invoice i
        JOIN invoice_line il ON il.invoice_id = i.id
    """;

        BigDecimal result = BigDecimal.ZERO;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                result = rs.getBigDecimal("weighted_turnover");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // ==========================================
    // Q5 A- Totaux HT, TVA et TTC par facture
    // ==========================================
    public List<InvoiceTaxSummary> findInvoiceTaxSummaries() {
        List<InvoiceTaxSummary> results = new ArrayList<>();

        String sql = """
        SELECT 
            i.id AS invoice_id,
            ROUND(SUM(il.quantity * il.unit_price), 2) AS total_ht,
            ROUND(SUM(il.quantity * il.unit_price) * (tc.rate/100), 2) AS total_tva,
            ROUND(SUM(il.quantity * il.unit_price) * (1 + tc.rate/100), 2) AS total_ttc
        FROM invoice i
        JOIN invoice_line il ON il.invoice_id = i.id
        JOIN tax_config tc ON tc.label = 'TVA STANDARD'
        GROUP BY i.id, tc.rate
        ORDER BY i.id
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                results.add(new InvoiceTaxSummary(
                        rs.getInt("invoice_id"),
                        rs.getBigDecimal("total_ht"),
                        rs.getBigDecimal("total_tva"),
                        rs.getBigDecimal("total_ttc")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    // ==========================================
    // Q5 - Chiffre d'affaires TTC pondéré
    // ==========================================
    public BigDecimal computeWeightedTurnoverTtc() {
        String sql = """
        SELECT
            SUM(
                CASE 
                    WHEN status = 'PAID' THEN il.quantity * il.unit_price * (1 + tc.rate/100) * 1
                    WHEN status = 'CONFIRMED' THEN il.quantity * il.unit_price * (1 + tc.rate/100) * 0.5
                    WHEN status = 'DRAFT' THEN il.quantity * il.unit_price * (1 + tc.rate/100) * 0 
                END
            ) AS weighted_ttc
        FROM invoice i
        JOIN invoice_line il ON il.invoice_id = i.id
        JOIN tax_config tc ON tc.label = 'TVA STANDARD'
    """;

        BigDecimal result = BigDecimal.ZERO;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                result = rs.getBigDecimal("weighted_ttc");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
}
