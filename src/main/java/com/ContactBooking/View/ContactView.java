package com.ContactBooking.View;

import com.ContactBooking.Controller.ContactController;
import com.ContactBooking.Model.Contact;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ContactView {

    private final ContactController controller;
    private TableView<Contact> table;
    private TextField nameField, phoneField, emailField;

    // Constructor that accepts a controller instance
    public ContactView(ContactController controller) {
        this.controller = controller;
    }

    public void start(Stage stage) {
        // Input fields
        nameField = new TextField();
        nameField.setPromptText("Name");

        phoneField = new TextField();
        phoneField.setPromptText("Phone");

        emailField = new TextField();
        emailField.setPromptText("Email");

        // Buttons
        Button addButton = new Button("Add");
        addButton.setOnAction(e -> addContact());

        Button editButton = new Button("Edit");
        editButton.setOnAction(e -> editContact());

        Button deleteButton = new Button("Delete");
        deleteButton.setOnAction(e -> deleteContact());

        HBox form = new HBox(10, nameField, phoneField, emailField, addButton, editButton, deleteButton);
        form.setPadding(new Insets(10));

        // TableView setup
        table = new TableView<>();
        table.setItems(controller.getContacts()); // now controller is never null

        TableColumn<Contact, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Contact, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));

        TableColumn<Contact, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        table.getColumns().addAll(nameCol, phoneCol, emailCol);

        VBox layout = new VBox(10, form, table);
        layout.setPadding(new Insets(10));

        Scene scene = new Scene(layout, 700, 400);
        stage.setScene(scene);
        stage.setTitle("JavaFX Contact Book");
        stage.show();
    }

    private void addContact() {
        if (controller.addContact(nameField.getText(), phoneField.getText(), emailField.getText())) {
            clearFields();
        }
    }

    private void editContact() {
        Contact selected = table.getSelectionModel().getSelectedItem();
        if (selected != null && controller.updateContact(selected, nameField.getText(), phoneField.getText(), emailField.getText())) {
            table.refresh();
            clearFields();
        }
    }

    private void deleteContact() {
        Contact selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            controller.deleteContact(selected);
        }
    }

    private void clearFields() {
        nameField.clear();
        phoneField.clear();
        emailField.clear();
    }
}
