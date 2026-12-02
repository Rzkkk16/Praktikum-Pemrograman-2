package com.example.module7.dao;

import com.example.module7.model.Book;
import javafx.collections.ObservableList;

public interface BookDao {
    void addBook(Book book);
    ObservableList<Book> findAllBooks();
    void updateBook(Book book);
    void deleteBook(int bookId);
}
