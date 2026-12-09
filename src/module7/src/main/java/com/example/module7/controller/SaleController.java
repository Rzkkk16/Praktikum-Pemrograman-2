package com.example.module7.controller;

import com.example.module7.model.Book;
import com.example.module7.model.Customer;
import com.example.module7.model.Sale;
import com.example.module7.service.BookService;
import com.example.module7.service.CustomerService;
import com.example.module7.service.SaleService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class SaleController {
    @FXML private TextField quantityField;
    @FXML private ComboBox<Book> bookCombo;
    @FXML private ComboBox<Customer> customerCombo;
    @FXML private DatePicker datePicker;

    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> priceColumn;
    @FXML private TableColumn<Sale, Double> totalPriceColumn;
    @FXML private TableColumn<Sale, LocalDate> dateColumn;
    @FXML private TableColumn<Sale, String> bookColumn;
    @FXML private TableColumn<Sale, String> customerColumn;

    private final SaleService saleService = new SaleService();
    private final BookService bookService = new BookService();
    private final CustomerService customerService = new CustomerService();

    @FXML
    public void initialize() {
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        totalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("saleDate"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        customerColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        loadSales();
        datePicker.setValue(LocalDate.now());

        saleTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, selectedSale) -> {
                    if (selectedSale != null) {
                        quantityField.setText(String.valueOf(selectedSale.getQuantity()));
                        datePicker.setValue(selectedSale.getSaleDate());
                    }
                }
        );
    }

    private void loadSales() {
        bookCombo.setItems(bookService.findAllBooks());
        customerCombo.setItems(customerService.findAllCustomers());
        saleTable.setItems(saleService.findAllSales());
    }

    private void clearFields() {
        quantityField.clear();
        bookCombo.setValue(null);
        customerCombo.setValue(null);
        datePicker.setValue(LocalDate.now());
        saleTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private Sale createSale(int saleId) {
        Book book = bookCombo.getValue();
        Customer customer = customerCombo.getValue();
        int quantity = Integer.parseInt(quantityField.getText());
        return new Sale(saleId, quantity, quantity * book.getPrice(), datePicker.getValue(),
                book.getTitle(), customer.getEmail(), book.getPrice());
    }

    @FXML
    private void handleAddSale() {
        try {
            saleService.addSale(createSale(0));
            loadSales();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Quantity must be a number.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        } catch (NullPointerException e) {
            showAlert("Validation Error", "Please select a book and customer.");
        }
    }

    @FXML
    private void handleEditSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to edit.");
            return;
        }

        try {
            Sale updatedSale = createSale(selected.getSaleId());
            saleService.updateSale(updatedSale);
            loadSales();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Quantity must be a number.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        } catch (NullPointerException e) {
            showAlert("Validation Error", "Please select a book and customer.");
        }
    }

    @FXML
    private void handleDeleteSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to delete.");
            return;
        }

        saleService.deleteSale(selected.getSaleId());
        loadSales();
        clearFields();
    }

    public void refreshData() {
        loadSales();
    }
}
