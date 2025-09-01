import java.io.*;
import java.util.*;

public class ContactCSV {
    public static void saveContacts(List<Contact> contacts, String filename){
        try(FileWriter writer = new FileWriter(filename)) {
            for (Contact c : contacts) {
                writer.write(c.getName() + "," + c.getPhone() + "," + c.getEmail() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Couldn't save contact: "+ e.getMessage());
        }
    }

    public static List<Contact> loadContacts(String filename){
        List<Contact> contacts = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    Contact contact = new Contact(data[0], data[2], data[1]);
                    contacts.add(contact);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading resources: " + e.getMessage());
        }

        return contacts;
    }
}
