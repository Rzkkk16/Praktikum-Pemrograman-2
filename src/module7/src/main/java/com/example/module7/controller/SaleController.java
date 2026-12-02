package com.example.module7.controller;

import com.example.module7.model.Book;
import com.example.module7.model.Customer;
import com.example.module7.model.Sale;
import com.example.module7.service.BookService;
import com.example.module7.service.CustomerService;
import com.example.module7.service.SaleService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class SaleController {
    @FXML private TextField quantityField;
    @FXML private ComboBox<Book> bookCombo;
    @FXML private ComboBox<Customer> customerCombo;
    @FXML private DatePicker datePicker;
    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> totalColumn;
    @FXML private TableColumn<Sale, LocalDate> dateColumn;
    @FXML private TableColumn<Sale, String> bookColumn, customerColumn;
    private final SaleService saleService = new SaleService();
    private final BookService bookService = new BookService();
    private final CustomerService customerService = new CustomerService();

    @FXML public void initialize() {
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("saleDate"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        customerColumn.setCellValueFactory(new PropertyValueFactory<>("customerEmail"));
        bookCombo.setCellFactory(v -> new ListCell<>() { @Override protected void updateItem(Book b, boolean empty) { super.updateItem(b, empty); setText(empty || b == null ? null : b.getTitle()); } });
        bookCombo.setButtonCell(new ListCell<>() { @Override protected void updateItem(Book b, boolean empty) { super.updateItem(b, empty); setText(empty || b == null ? null : b.getTitle()); } });
        customerCombo.setCellFactory(v -> new ListCell<>() { @Override protected void updateItem(Customer c, boolean empty) { super.updateItem(c, empty); setText(empty || c == null ? null : c.getName()); } });
        customerCombo.setButtonCell(new ListCell<>() { @Override protected void updateItem(Customer c, boolean empty) { super.updateItem(c, empty); setText(empty || c == null ? null : c.getName()); } });
        saleTable.getSelectionModel().selectedItemProperty().addListener((o, old, s) -> {
            if (s != null) {
                quantityField.setText(String.valueOf(s.getQuantity())); datePicker.setValue(s.getSaleDate());
                bookCombo.getItems().stream().filter(b -> b.getTitle().equals(s.getBookTitle())).findFirst().ifPresent(bookCombo::setValue);
                customerCombo.getItems().stream().filter(c -> c.getEmail().equals(s.getCustomerEmail())).findFirst().ifPresent(customerCombo::setValue);
            }
        });
        refreshData();
    }
    public void refreshData() {
        bookCombo.setItems(bookService.findAllBooks()); customerCombo.setItems(customerService.findAllCustomers());
        saleTable.setItems(saleService.findAllSales()); if (datePicker.getValue() == null) datePicker.setValue(LocalDate.now());
    }
    @FXML private void handleAddSale() { run(() -> saleService.addSale(readSale(0))); }
    @FXML private void handleEditSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Pilih transaksi yang akan diubah."); return; }
        run(() -> saleService.updateSale(readSale(selected.getSaleId())));
    }
    @FXML private void handleDeleteSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Pilih transaksi yang akan dihapus."); return; }
        run(() -> saleService.deleteSale(selected.getSaleId()));
    }
    private Sale readSale(int id) {
        int quantity = Integer.parseInt(quantityField.getText().trim());
        Book book = bookCombo.getValue(); Customer customer = customerCombo.getValue();
        if (book == null || customer == null) throw new IllegalArgumentException("Pilih buku dan pelanggan.");
        return new Sale(id, quantity, quantity * book.getPrice(), datePicker.getValue(), book.getTitle(), customer.getEmail());
    }
    private void run(Runnable action) {
        try { action.run(); refreshData(); clear(); }
        catch (NumberFormatException e) { alert("Jumlah harus berupa angka bulat."); }
        catch (IllegalArgumentException | IllegalStateException e) { alert(e.getMessage()); }
    }
    private void clear() { quantityField.clear(); bookCombo.setValue(null); customerCombo.setValue(null); datePicker.setValue(LocalDate.now()); saleTable.getSelectionModel().clearSelection(); }
    private void alert(String message) { new Alert(Alert.AlertType.WARNING, message).showAndWait(); }
}
