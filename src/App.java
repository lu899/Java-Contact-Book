import java.util.*;

public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static ContactBook contactBook = new ContactBook();
    public static void main(String[] args) throws Exception {
        System.out.println("My Contact book");
        boolean isRunning = true;

        while (isRunning) {
            System.out.println();
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. View All Contacts");
            System.out.println("5. Exit");
            System.out.println();

            System.out.print("What do you want to do? ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addContact();
                case 2 -> searchContact();
                case 3 -> deleteContact();
                case 4 -> contactBook.viewAllContacts();
                case 5 -> isRunning = false;        
                default -> System.out.println("Invalid choice! Try Again");
            }
        }

        scanner.close();
    }

    private static void addContact(){
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        contactBook.addContact(name, email, phone);
    }

    private static void searchContact(){
        System.out.print("Enter contact name: ");
        String name = scanner.nextLine();
        contactBook.searchContact(name);
    }

    private static void deleteContact(){
        System.out.println("Enter contact name: ");
        String name = scanner.nextLine();
        contactBook.deleteContact(name, scanner);
    }
}
