import java.util.HashMap;
import java.util.Map;

public class AddressBookSystem {

    private HashMap<String, AddressBook> addressBooks;

    public AddressBookSystem() {
        addressBooks = new HashMap<>();
    }

    // UC5: Add a new Address Book with a unique name
    public boolean addAddressBook(String name) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Address Book name cannot be empty.");
            return false;
        }

        for (String existingName : addressBooks.keySet()) {
            if (existingName.equalsIgnoreCase(name.trim())) {
                System.out.println("Address Book already exists!");
                return false;
            }
        }

        addressBooks.put(name.trim(), new AddressBook());

        System.out.println("Address Book created successfully!");
        return true;
    }

    // Get an Address Book by name
    public AddressBook getAddressBook(String name) {

        for (Map.Entry<String, AddressBook> entry : addressBooks.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name.trim())) {
                return entry.getValue();
            }
        }

        return null;
    }

    // Display all Address Book names
    public void displayAddressBooks() {

        if (addressBooks.isEmpty()) {
            System.out.println("No Address Books available.");
            return;
        }

        System.out.println("\nAvailable Address Books:");

        for (String name : addressBooks.keySet()) {
            System.out.println("- " + name);
        }
    }
}