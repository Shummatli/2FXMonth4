package com.example.fxmonth;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.UUID;

public class HelloController {

    @FXML
    private TableView<Customer> customerTable;
    @FXML
    private TableColumn<Customer, String> nameColumn;
    @FXML
    private TableColumn<Customer, String> emailColumn;
    @FXML
    private TableColumn<Customer, String> phoneColumn;

    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField phoneField;

    private final ObservableList<Customer> customerData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        emailColumn.setCellValueFactory(cellData -> cellData.getValue().emailProperty());
        phoneColumn.setCellValueFactory(cellData -> cellData.getValue().phoneProperty());

        // Add some sample data
        customerData.add(new Customer(UUID.randomUUID().toString(), "John Doe", "john.doe@example.com", "123-456-7890"));
        customerData.add(new Customer(UUID.randomUUID().toString(), "Jane Smith", "jane.smith@example.com", "098-765-4321"));

        customerTable.setItems(customerData);
    }

    @FXML
    protected void addCustomer() {
        String name = nameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();

        if (name != null && !name.isEmpty()) {
            customerData.add(new Customer(UUID.randomUUID().toString(), name, email, phone));
            nameField.clear();
            emailField.clear();
            phoneField.clear();
        }
    }
}
