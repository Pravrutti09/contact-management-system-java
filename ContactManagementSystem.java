import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagementSystem {
    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("Select an option:");
            System.out.println("1. Add a contact");
            System.out.println("2. List all contacts");
            System.out.println("3. Search for a contact");
            System.out.println("4. Delete a contact");
            System.out.println("5. Exit");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    addContact(contacts, scanner);
                    break;
                case 2:
                    listContacts(contacts);
                    break;
                case 3:
                    searchContact(contacts, scanner);
                    break;
                case 4:
                    deleteContact(contacts, scanner);
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    
    private static void addContact(ArrayList<Contact> contacts, Scanner scanner) {
        System.out.println("Enter the name:");
        String name = scanner.next();
        System.out.println("Enter the phone number:");
        String phone = scanner.next();
        Contact contact = new Contact(name, phone);
        contacts.add(contact);
        System.out.println("Contact added successfully");
    }
    
    private static void listContacts(ArrayList<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts to display");
        } else {
            for (int i = 0; i < contacts.size(); i++) {
                Contact contact = contacts.get(i);
                System.out.println((i + 1) + ". " + contact.getName() + " (" + contact.getPhone() + ")");
            }
        }
    }
    
    private static void searchContact(ArrayList<Contact> contacts, Scanner scanner) {
        System.out.println("Enter the name to search:");
        String name = scanner.next();
        boolean found = false;
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            if (contact.getName().equalsIgnoreCase(name)) {
                System.out.println("Contact found:");
                System.out.println(contact.getName() + " (" + contact.getPhone() + ")");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Contact not found");
        }
    }
    
    private static void deleteContact(ArrayList<Contact> contacts, Scanner scanner) {
        System.out.println("Enter the name to delete:");
        String name = scanner.next();
        boolean deleted = false;
        for (int i = 0; i < contacts.size(); i++) {
            Contact contact = contacts.get(i);
            if (contact.getName().equalsIgnoreCase(name)) {
                contacts.remove(i);
                System.out.println("Contact deleted successfully");
                deleted = true;
                break;
            }
        }
        if (!deleted) {
            System.out.println("Contact not found");
        }
    }
}

class Contact {
    private String name;
    private String phone;
    
    public Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
    
    public String getName() {
        return name;
    }
    
    public String getPhone() {
        return phone;
    }
}