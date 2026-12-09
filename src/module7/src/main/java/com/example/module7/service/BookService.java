package com.example.module7.service;

import com.example.module7.dao.BookDao;
import com.example.module7.dao.impl.BookDaoImpl;
import com.example.module7.model.Book;
import javafx.collections.ObservableList;

public class BookService {
    private final BookDao bookDao = new BookDaoImpl();

    public void addBook(Book book) {
        validateBook(book);
        bookDao.addBook(book);
    }

    public ObservableList<Book> findAllBooks() {
        return bookDao.findAllBooks();
    }

    public void updateBook(Book book) {
        validateBook(book);
        bookDao.updateBook(book);
    }

    public void deleteBook(int bookId) {
        bookDao.deleteBook(bookId);
    }

    private void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty() ||
                book.getAuthor() == null || book.getAuthor().isEmpty()) {
            throw new IllegalArgumentException("All book fields must be filled.");
        }
    }
}
