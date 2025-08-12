package com.ContactBooking.Controller;

import com.ContactBooking.Model.Contact;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

public class ContactController {

    private ObservableList<Contact> contacts;

    public ContactController() {
        // Initialize the contacts list
        contacts = FXCollections.observableArrayList();
    }

    public boolean addContact(String name, String phone, String email) {
        if (!validateInput(name, phone, email)) return false;
        contacts.add(new Contact(name, phone, email));
        return true;
    }

    public boolean updateContact(Contact contact, String name, String phone, String email) {
        if (!validateInput(name, phone, email)) return false;
        contact.setName(name);
        contact.setPhone(phone);
        contact.setEmail(email);
        return true;
    }

    public void deleteContact(Contact contact) {
        contacts.remove(contact);
    }

    public ObservableList<Contact> getContacts() {
        return contacts;
    }

    private boolean validateInput(String name, String phone, String email) {
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            showAlert("All fields must be filled!");
            return false;
        }
        if (!phone.matches("\\d{10}")) {
            showAlert("Phone must be 10 digits.");
            return false;
        }
        if (!email.matches("^\\S+@\\S+\\.\\S+$")) {
            showAlert("Invalid email format.");
            return false;
        }
        return true;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}