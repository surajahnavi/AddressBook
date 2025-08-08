package controller;
import model.Contact;
import model.ContactModel;
import view.ContactView;

public class ContactController {
    private ContactModel model;
    private ContactView view;

    public ContactController(ContactModel model, ContactView view) {
        this.model = model;
        this.view = view;
    }

    public void addContact(String name, String phone, String email, String address) {
        model.addContact(new Contact(name, phone, email, address));
        view.showMessage("Contact added successfully!");
    }

    public void deleteContact(String name) {
        model.deleteContact(name);
        view.showMessage("Contact deleted successfully!");
    }

    public void showAllContacts() {
        view.showContacts(model.getAllContacts());
    }

    public void searchContact(String name) {
        view.showContacts(model.searchByName(name));
    }
}
