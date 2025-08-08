package controller;

import controller.ContactController;
import model.ContactModel;
import view.ContactView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactModel model = new ContactModel();
        ContactView view = new ContactView();
        ContactController controller = new ContactController(model, view);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add Contact\n2. Delete Contact\n3. View All Contacts\n4. Search Contact\n5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter address: ");
                    String address = sc.nextLine();
                    controller.addContact(name, phone, email, address);
                    break;
                case 2:
                    System.out.print("Enter name to delete: ");
                    controller.deleteContact(sc.nextLine());
                    break;
                case 3:
                    controller.showAllContacts();
                    break;
                case 4:
                    System.out.print("Enter name to search: ");
                    controller.searchContact(sc.nextLine());
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

