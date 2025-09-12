import java.awt.Font;
import java.util.*;
import javax.swing.*;

public class ContactBook{
    private static final String FILENAME = "contacts.csv";
    private List<Contact> contacts = ContactCSV.loadContacts(FILENAME);

    public List<Contact> getContacts(){
        return contacts;
    }

    public void addContact(String name, String email, String phone){
        Contact contact = new Contact(name, email, phone);
        if (contacts.contains(contact)) {
            JOptionPane.showMessageDialog(null, "Contact already available!!");
        } else {
            contacts.add(contact);
            JOptionPane.showMessageDialog(null, name + " added successfully!");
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

    public void deleteContact(String name){
        ArrayList<Contact> matchingContacts = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                matchingContacts.add(contact);
            }
        }

        if (matchingContacts.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Contact not found");
        } else if(matchingContacts.size() == 1){
            contacts.remove(matchingContacts.get(0));
            JOptionPane.showMessageDialog(null, name + " has been deleted successfully");
        } else {
            JFrame frame = new JFrame();
            frame.setSize(500, 500);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel main = new JPanel();
            main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

            JLabel label = new JLabel("Multiple contacts found with the name " + name + ":");
            label.setFont(new Font("Verdana", Font.BOLD, 25));
            main.add(label);

            for(int i=0; i< matchingContacts.size(); i++){
                Contact c = matchingContacts.get(i);

                JPanel cPanel = new JPanel();
                cPanel.setLayout(new BoxLayout(cPanel, BoxLayout.Y_AXIS));

                JLabel nameLabel = new JLabel((i+1) + c.getName());
                nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                JLabel email = new JLabel(c.getEmail());
                email.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                JLabel phone = new JLabel(c.getPhone());
                phone.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                cPanel.add(nameLabel);
                cPanel.add(email);
                cPanel.add(phone);
                main.add(cPanel);
            }

            frame.getContentPane().add(main);
            frame.setVisible(true);

            int choice = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter the number of the contact to delete: "));
            try {
                if (choice >= 1 && choice <= matchingContacts.size()) {
                    contacts.remove(matchingContacts.get(choice-1));
                    JOptionPane.showMessageDialog(frame, "Contact deleted successfully");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid choice. Deletion cancelled.");
                }
            } catch (InputMismatchException e) {
                JOptionPane.showMessageDialog(frame, "Invalid input. Deletion cancelled");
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