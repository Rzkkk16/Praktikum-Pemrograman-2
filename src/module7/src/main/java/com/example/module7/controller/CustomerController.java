package com.example.module7.controller;

import com.example.module7.model.Customer;
import com.example.module7.service.CustomerService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CustomerController {
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TableView<Customer> customerTable;
    @FXML private TableColumn<Customer, String> nameColumn, emailColumn, phoneColumn;

    private final CustomerService customerService = new CustomerService();

    @FXML public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        loadCustomers();
        customerTable.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) { nameField.setText(selected.getName()); emailField.setText(selected.getEmail()); phoneField.setText(selected.getPhone()); }
        });
    }
    private void loadCustomers() { customerTable.setItems(customerService.findAllCustomers()); }
    private Customer readCustomer(int id) { return new Customer(id, nameField.getText().trim(), emailField.getText().trim(), phoneField.getText().trim()); }
    private void run(Runnable action) {
        try { action.run(); loadCustomers(); clearFields(); }
        catch (IllegalArgumentException | IllegalStateException e) { showAlert(e.getMessage()); }
    }
    private void clearFields() { nameField.clear(); emailField.clear(); phoneField.clear(); customerTable.getSelectionModel().clearSelection(); }
    private void showAlert(String message) { new Alert(Alert.AlertType.WARNING, message).showAndWait(); }
    @FXML private void handleAddCustomer() { run(() -> customerService.addCustomer(readCustomer(0))); }
    @FXML private void handleEditCustomer() {
        Customer selected = customerTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Please select a customer from the table to edit."); return; }
        run(() -> customerService.updateCustomer(readCustomer(selected.getCustomerId())));
    }
    @FXML private void handleDeleteCustomer() {
        Customer selected = customerTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showAlert("Please select a customer from the table to delete."); return; }
        run(() -> customerService.deleteCustomer(selected.getCustomerId()));
    }
}
