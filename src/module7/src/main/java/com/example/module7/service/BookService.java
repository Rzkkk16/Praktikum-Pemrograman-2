package com.example.module7.service;

import com.example.module7.dao.BookDao;
import com.example.module7.dao.impl.BookDaoImpl;
import com.example.module7.model.Book;
import javafx.collections.ObservableList;

public class BookService {
    private final BookDao dao = new BookDaoImpl();
    public ObservableList<Book> findAllBooks() { return dao.findAllBooks(); }
    public void addBook(Book book) { validate(book); dao.addBook(book); }
    public void updateBook(Book book) { validate(book); dao.updateBook(book); }
    public void deleteBook(int id) { if (id <= 0) throw new IllegalArgumentException("ID buku tidak valid."); dao.deleteBook(id); }
    private void validate(Book b) {
        if (b == null || b.getTitle() == null || b.getTitle().isBlank() || b.getAuthor() == null || b.getAuthor().isBlank()) throw new IllegalArgumentException("Judul dan penulis wajib diisi.");
        if (!Double.isFinite(b.getPrice()) || b.getPrice() < 0 || b.getStock() < 0) throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
    }
}
