
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class AddressBook {

    private ArrayList<ContactPerson> contacts;

    public AddressBook() {
        contacts = new ArrayList<>();
    }

    // UC1: Add a new contact
    public void addContact(ContactPerson contact) {
        contacts.add(contact);
        System.out.println("\nContact added successfully!");
    }

    // Display all contacts
    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("\nAddress Book is empty.");
            return;
        }

        for (ContactPerson contact : contacts) {
            contact.displayContact();
        }
    }

    // UC2: Edit an existing contact using person's name
    public void editContact(String firstName, String lastName,
                            Scanner scanner) {

        for (ContactPerson contact : contacts) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {

                System.out.println("\nContact found. Enter updated details.");

                System.out.print("Enter New First Name: ");
                contact.setFirstName(scanner.nextLine());

                System.out.print("Enter New Last Name: ");
                contact.setLastName(scanner.nextLine());

                System.out.print("Enter New Address: ");
                contact.setAddress(scanner.nextLine());

                System.out.print("Enter New City: ");
                contact.setCity(scanner.nextLine());

                System.out.print("Enter New State: ");
                contact.setState(scanner.nextLine());

                System.out.print("Enter New ZIP: ");
                contact.setZip(scanner.nextLine());

                System.out.print("Enter New Phone Number: ");
                contact.setPhoneNumber(scanner.nextLine());

                System.out.print("Enter New Email: ");
                contact.setEmail(scanner.nextLine());

                System.out.println("\nContact updated successfully!");
                return;
            }
        }

        System.out.println("\nContact not found!");
    }

    // UC3: Delete an existing contact using person's name
    public void deleteContact(String firstName, String lastName) {

        Iterator<ContactPerson> iterator = contacts.iterator();

        while (iterator.hasNext()) {

            ContactPerson contact = iterator.next();

            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {

                iterator.remove();

                System.out.println("\nContact deleted successfully!");
                return;
            }
        }

        System.out.println("\nContact not found!");
    }
}
