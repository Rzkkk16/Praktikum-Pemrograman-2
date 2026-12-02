package com.example.module7.controller;

import com.example.module7.model.Book;
import com.example.module7.service.BookService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class BookController {
    @FXML private TextField titleField, authorField, priceField, stockField;
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleColumn, authorColumn;
    @FXML private TableColumn<Book, Double> priceColumn;
    @FXML private TableColumn<Book, Integer> stockColumn;
    private final BookService service = new BookService();

    @FXML public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stock"));
        bookTable.getSelectionModel().selectedItemProperty().addListener((o, old, b) -> {
            if (b != null) { titleField.setText(b.getTitle()); authorField.setText(b.getAuthor()); priceField.setText(String.valueOf(b.getPrice())); stockField.setText(String.valueOf(b.getStock())); }
        });
        refreshData();
    }
    public void refreshData() { bookTable.setItems(service.findAllBooks()); }
    @FXML private void handleAddBook() { run(() -> service.addBook(readBook(0))); }
    @FXML private void handleEditBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Pilih buku yang akan diubah."); return; }
        run(() -> service.updateBook(readBook(selected.getBookId())));
    }
    @FXML private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Pilih buku yang akan dihapus."); return; }
        run(() -> service.deleteBook(selected.getBookId()));
    }
    private Book readBook(int id) { return new Book(id, titleField.getText().trim(), authorField.getText().trim(), Double.parseDouble(priceField.getText().trim()), Integer.parseInt(stockField.getText().trim())); }
    private void run(Runnable action) {
        try { action.run(); refreshData(); clear(); }
        catch (NumberFormatException e) { alert("Harga dan stok harus berupa angka."); }
        catch (IllegalArgumentException | IllegalStateException e) { alert(e.getMessage()); }
    }
    private void clear() { titleField.clear(); authorField.clear(); priceField.clear(); stockField.clear(); bookTable.getSelectionModel().clearSelection(); }
    private void alert(String message) { new Alert(Alert.AlertType.WARNING, message).showAndWait(); }
}
