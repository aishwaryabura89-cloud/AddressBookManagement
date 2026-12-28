
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        System.out.println("Welcome to Address Book Management System");

        int choice = -1;

        do {
            System.out.println("\n----- Address Book Menu -----");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Display Contacts");
            System.out.println("4. Delete Contact");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter First Name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Enter Address: ");
                    String address = scanner.nextLine();

                    System.out.print("Enter City: ");
                    String city = scanner.nextLine();

                    System.out.print("Enter State: ");
                    String state = scanner.nextLine();

                    System.out.print("Enter ZIP: ");
                    String zip = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phoneNumber = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    ContactPerson contact = new ContactPerson(
                            firstName, lastName, address, city,
                            state, zip, phoneNumber, email
                    );

                    addressBook.addContact(contact);
                    break;

                case 2:
                    System.out.print("Enter First Name to Edit: ");
                    String searchFirstName = scanner.nextLine();

                    System.out.print("Enter Last Name to Edit: ");
                    String searchLastName = scanner.nextLine();

                    addressBook.editContact(
                            searchFirstName, searchLastName, scanner
                    );
                    break;

                case 3:
                    addressBook.displayContacts();
                    break;

                case 4:
                    System.out.print("Enter First Name to Delete: ");
                    String deleteFirstName = scanner.nextLine();

                    System.out.print("Enter Last Name to Delete: ");
                    String deleteLastName = scanner.nextLine();

                    addressBook.deleteContact(
                            deleteFirstName, deleteLastName
                    );
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
