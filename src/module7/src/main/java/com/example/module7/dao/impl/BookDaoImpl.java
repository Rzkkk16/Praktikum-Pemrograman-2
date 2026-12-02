package com.example.module7.dao.impl;

import com.example.module7.config.DatabaseConnection;
import com.example.module7.dao.BookDao;
import com.example.module7.model.Book;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class BookDaoImpl implements BookDao {
    @Override
    public void addBook(Book book) {
        String sql = "INSERT INTO books(title, author, price, stock) VALUES (?, ?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, book.getTitle()); s.setString(2, book.getAuthor());
            s.setDouble(3, book.getPrice()); s.setInt(4, book.getStock()); s.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException("Gagal menambahkan buku", e); }
    }

    @Override
    public ObservableList<Book> findAllBooks() {
        ObservableList<Book> books = FXCollections.observableArrayList();
        String sql = "SELECT book_id, title, author, price, stock FROM books ORDER BY book_id";
        try (Connection c = DatabaseConnection.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            while (r.next()) books.add(new Book(r.getInt("book_id"), r.getString("title"), r.getString("author"), r.getDouble("price"), r.getInt("stock")));
            return books;
        } catch (SQLException e) { throw new IllegalStateException("Gagal memuat buku", e); }
    }

    @Override
    public void updateBook(Book book) {
        String sql = "UPDATE books SET title=?, author=?, price=?, stock=? WHERE book_id=?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, book.getTitle()); s.setString(2, book.getAuthor()); s.setDouble(3, book.getPrice());
            s.setInt(4, book.getStock()); s.setInt(5, book.getBookId());
            if (s.executeUpdate() == 0) throw new IllegalArgumentException("Buku tidak ditemukan.");
        } catch (SQLException e) { throw new IllegalStateException("Gagal mengubah buku", e); }
    }

    @Override
    public void deleteBook(int bookId) {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement("DELETE FROM books WHERE book_id=?")) {
            s.setInt(1, bookId);
            if (s.executeUpdate() == 0) throw new IllegalArgumentException("Buku tidak ditemukan.");
        } catch (SQLException e) { throw new IllegalStateException("Gagal menghapus buku", e); }
    }
}
