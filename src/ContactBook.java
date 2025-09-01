import java.util.*;

public class ContactBook{
    private static final String FILENAME = "contacts.csv";
    private List<Contact> contacts = ContactCSV.loadContacts(FILENAME);

    public List<Contact> getContacts(){
        return contacts;
    }

    public void addContact(String name, String email, String phone){
        Contact contact = new Contact(name, email, phone);
        if (contacts.contains(contact)) {
            System.out.println("Contact already available!!");
        } else {
            contacts.add(contact);
            System.out.println(name + " added successfully!!");
        }
    }

    public void searchContact(String name){
        boolean found = false;
        for (Contact contact : contacts) {
            if(contact.getName().equalsIgnoreCase(name)){
                System.out.println("Contact found!!");
                System.out.println(contact.toString());
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Contact not found with name: " + name);
        }
    }

    public void deleteContact(String name, Scanner scanner){
        ArrayList<Contact> matchingContacts = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                matchingContacts.add(contact);
            }
        }

        if (matchingContacts.isEmpty()) {
            System.out.println("Contact not found");
        } else if(matchingContacts.size() == 1){
            contacts.remove(matchingContacts.get(0));
            System.out.println(name + " has been deleted successfully");
        } else {
            System.out.println("Multiple contacts found with the name " + name + ":");
            for(int i=0; i< matchingContacts.size(); i++){
                System.out.println((i+1) + ". " + matchingContacts.get(i).toString());
                System.out.println();
            }

            System.out.print("Enter the number of the contact to delete: ");
            try {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= matchingContacts.size()) {
                    contacts.remove(matchingContacts.get(choice-1));
                    System.out.println("Contact deleted successfully");
                } else {
                    System.out.println("Invalid choice. Deletion cancelled.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Deletion cancelled");
            }
        }
    }

    public void viewAllContacts(){
        for (int i=0; i < contacts.size(); i++) {
            System.out.println((i+1)+ ". " + contacts.get(i).toString());
            System.out.println();
        }
    }
}