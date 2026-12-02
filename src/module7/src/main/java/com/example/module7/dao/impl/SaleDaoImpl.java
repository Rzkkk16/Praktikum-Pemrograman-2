package com.example.module7.dao.impl;

import com.example.module7.config.DatabaseConnection;
import com.example.module7.dao.SaleDao;
import com.example.module7.model.Sale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class SaleDaoImpl implements SaleDao {
    private static final String SELECT = "SELECT s.sale_id, s.quantity, s.total_price, s.sale_date, b.title AS book_title, c.email AS customer_email FROM sales s JOIN books b ON b.book_id=s.book_id JOIN customers c ON c.customer_id=s.customer_id";

    @Override
    public void addSale(Sale sale) {
        String sql = "INSERT INTO sales(quantity, total_price, sale_date, book_id, customer_id) SELECT ?, ?, ?, b.book_id, c.customer_id FROM books b JOIN customers c WHERE b.title=? AND c.email=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, sale.getQuantity()); s.setDouble(2, sale.getTotalPrice());
            s.setDate(3, Date.valueOf(sale.getSaleDate())); s.setString(4, sale.getBookTitle()); s.setString(5, sale.getCustomerEmail());
            if (s.executeUpdate() == 0) throw new IllegalArgumentException("Buku atau pelanggan tidak ditemukan.");
        } catch (SQLException e) { throw new IllegalStateException("Gagal menambahkan transaksi", e); }
    }

    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> sales = FXCollections.observableArrayList();
        try (Connection c = DatabaseConnection.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(SELECT + " ORDER BY s.sale_id DESC")) {
            while (r.next()) sales.add(new Sale(r.getInt("sale_id"), r.getInt("quantity"), r.getDouble("total_price"), r.getDate("sale_date").toLocalDate(), r.getString("book_title"), r.getString("customer_email")));
            return sales;
        } catch (SQLException e) { throw new IllegalStateException("Gagal memuat transaksi", e); }
    }

    @Override
    public void updateSale(Sale sale) {
        String sql = "UPDATE sales s JOIN books b ON b.title=? JOIN customers c ON c.email=? SET s.quantity=?, s.total_price=?, s.sale_date=?, s.book_id=b.book_id, s.customer_id=c.customer_id WHERE s.sale_id=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, sale.getBookTitle()); s.setString(2, sale.getCustomerEmail()); s.setInt(3, sale.getQuantity());
            s.setDouble(4, sale.getTotalPrice()); s.setDate(5, Date.valueOf(sale.getSaleDate())); s.setInt(6, sale.getSaleId());
            if (s.executeUpdate() == 0) throw new IllegalArgumentException("Transaksi, buku, atau pelanggan tidak ditemukan.");
        } catch (SQLException e) { throw new IllegalStateException("Gagal mengubah transaksi", e); }
    }

    @Override
    public void deleteSale(int saleId) {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement("DELETE FROM sales WHERE sale_id=?")) {
            s.setInt(1, saleId);
            if (s.executeUpdate() == 0) throw new IllegalArgumentException("Transaksi tidak ditemukan.");
        } catch (SQLException e) { throw new IllegalStateException("Gagal menghapus transaksi", e); }
    }
}
