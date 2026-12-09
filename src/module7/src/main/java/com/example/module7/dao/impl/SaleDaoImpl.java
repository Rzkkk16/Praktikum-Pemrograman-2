package com.example.module7.dao.impl;

import com.example.module7.config.DatabaseConnection;
import com.example.module7.dao.SaleDao;
import com.example.module7.model.Sale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class SaleDaoImpl implements SaleDao {
    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();
        String query = "SELECT s.sale_id, s.quantity, s.total_price, s.sale_date, b.title AS book_title, c.email AS customer_email, c.name AS customer_name, b.price " +
                "FROM sales s " +
                "JOIN books b ON s.book_id = b.book_id " +
                "JOIN customers c ON s.customer_id = c.customer_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Sale sale = new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_price"),
                        rs.getDate("sale_date").toLocalDate(),
                        rs.getString("book_title"),
                        rs.getString("customer_email"),
                        rs.getDouble("price")
                );
                sale.setCustomerName(rs.getString("customer_name"));
                list.add(sale);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addSale(Sale sale) {
        String query = "INSERT INTO sales (quantity, total_price, sale_date, book_id, customer_id) " +
                "SELECT ?, ?, ?, b.book_id, c.customer_id FROM books b, customers c " +
                "WHERE b.title = ? AND c.email = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, sale.getQuantity());
            pstmt.setDouble(2, sale.getTotalPrice());
            pstmt.setDate(3, Date.valueOf(sale.getSaleDate()));
            pstmt.setString(4, sale.getBookTitle());
            pstmt.setString(5, sale.getCustomerEmail());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void updateSale(Sale sale) {
        String query = "UPDATE sales s " +
                "JOIN books b ON b.title = ? " +
                "JOIN customers c ON c.email = ? " +
                "SET s.quantity = ?, s.total_price = ?, s.sale_date = ?, s.book_id = b.book_id, s.customer_id = c.customer_id " +
                "WHERE s.sale_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, sale.getBookTitle());
            pstmt.setString(2, sale.getCustomerEmail());
            pstmt.setInt(3, sale.getQuantity());
            pstmt.setDouble(4, sale.getTotalPrice());
            pstmt.setDate(5, Date.valueOf(sale.getSaleDate()));
            pstmt.setInt(6, sale.getSaleId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteSale(int saleId) {
        String query = "DELETE FROM sales WHERE sale_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, saleId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
