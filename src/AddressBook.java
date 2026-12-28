
import java.util.ArrayList;

public class AddressBook {

    private ArrayList<ContactPerson> contacts;

    public AddressBook() {
        contacts = new ArrayList<>();
    }

    public void addContact(ContactPerson contact) {
        contacts.add(contact);
        System.out.println("\nContact added successfully!");
    }

    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("\nAddress Book is empty.");
            return;
        }

        for (ContactPerson contact : contacts) {
            contact.displayContact();
        }
    }
}
