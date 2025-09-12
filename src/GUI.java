import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI {
    private JFrame frame;
    private JPanel main;
    private static ContactBook contactBook = new ContactBook();

    public void go(){
        frame = new JFrame();
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        main = new JPanel();
        main.setBackground(new Color(175, 181, 157));
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Contact Book");
        heading.setFont(new Font("Segoe UI", Font.PLAIN, 30));
        heading.setForeground(new Color(47, 56, 58));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        main.add(heading);
        
        RoundedButton addButton = new RoundedButton("Add Contact", 20);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        addButton.setBackground(new Color(126,156, 146));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.setContentAreaFilled(false);
        addButton.setOpaque(false);
        addButton.addActionListener(new AddContact());

        RoundedButton viewButton = new RoundedButton("View All Contacts", 20);
        viewButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        viewButton.setBackground(new Color(126,156, 146));
        viewButton.setForeground(Color.WHITE);
        viewButton.setFocusPainted(false);
        viewButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        viewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        viewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewButton.addActionListener(new viewAllContacts());
        

        RoundedButton searchButton = new RoundedButton("Search Contact", 20);
        searchButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        searchButton.setBackground(new Color(126,156, 146));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchButton.addActionListener(new searchContact());
        

        RoundedButton deleteButton = new RoundedButton("Delete Contact", 20);
        deleteButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        deleteButton.setBackground(new Color(126,156, 146));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        deleteButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        deleteButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        deleteButton.addActionListener(new ActionListener() {      
            public void actionPerformed(ActionEvent event){
                String name = JOptionPane.showInputDialog("Enter name: ");
                contactBook.deleteContact(name);
            }
        });

        main.add(Box.createVerticalStrut(20));
        main.add(addButton);
        main.add(Box.createVerticalStrut(20));
        main.add(viewButton);
        main.add(Box.createVerticalStrut(20));
        main.add(searchButton);
        main.add(Box.createVerticalStrut(20));
        main.add(deleteButton);

        frame.getContentPane().add(main, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    class AddContact implements ActionListener{
        public void actionPerformed(ActionEvent event){
            String name = JOptionPane.showInputDialog(frame, "Enter Name:");
            String email = JOptionPane.showInputDialog(frame,"Enter email:");
            String phone = JOptionPane.showInputDialog(frame,"Enter phone:");

            contactBook.addContact(name, email, phone);
        }
    }

    class viewAllContacts implements ActionListener{
        public void actionPerformed(ActionEvent event){
            JFrame contactsFrame = new JFrame();
            contactsFrame.setSize(500, 500);
            contactsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel contactsPanel = new JPanel();
            contactsPanel.setBackground(new Color(212, 208, 185));
            contactsPanel.setLayout(new BoxLayout(contactsPanel, BoxLayout.Y_AXIS));

            JLabel contactLabel = new JLabel("All Contacts");
            contactLabel.setForeground(new Color(244, 241, 233));
            contactLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            contactLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));

            JScrollPane scrollPane = new JScrollPane(contactsPanel);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

            contactsPanel.add(contactLabel);
            contactsPanel.add(Box.createVerticalStrut(20));

            for (Contact c : contactBook.getContacts()) {
                RoundedPanel contactPanel = new RoundedPanel(30, new Color(171, 209, 198));
                contactPanel.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24)                );
                contactPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
                contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));

                JLabel name = new JLabel("Name: " + c.getName());
                name.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                JLabel email = new JLabel("Email: " + c.getEmail());
                email.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                JLabel phone = new JLabel("Phone: " + c.getPhone());
                phone.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                contactPanel.add(name);
                contactsPanel.add(Box.createVerticalStrut(10));
                contactPanel.add(email);
                contactsPanel.add(Box.createVerticalStrut(10));
                contactPanel.add(phone);
                contactsPanel.add(contactPanel);
                contactsPanel.add(Box.createVerticalStrut(20));
            }

            contactsFrame.getContentPane().add(scrollPane);
            contactsFrame.setVisible(true);
        }
    }

    class searchContact implements ActionListener{
        public void actionPerformed(ActionEvent event){
            String name = JOptionPane.showInputDialog(frame, "Enter Name:");
            boolean found = false;

            JFrame searchedFrame = new JFrame();
            searchedFrame.setSize(500, 500);
            searchedFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

            for (Contact contact : contactBook.getContacts()) {
                if(contact.getName().equalsIgnoreCase(name)){
                    RoundedPanel contactPanel = new RoundedPanel(30, new Color(171, 209, 198));
                    contactPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
                    contactPanel.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24)
                    );
                    contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));

                    JLabel nameLabel = new JLabel("Name: " + contact.getName());
                    nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                    JLabel email = new JLabel("Email: " + contact.getEmail());
                    email.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                    JLabel phone = new JLabel("Phonw: " + contact.getPhone());
                    phone.setFont(new Font("Segoe UI", Font.PLAIN, 22));

                    contactPanel.add(nameLabel);
                    contactPanel.add(email);
                    contactPanel.add(phone);
                    mainPanel.add(Box.createVerticalStrut(15));
                    mainPanel.add(contactPanel);
                    found = true;
                }
            }

            if (found) {
                searchedFrame.getContentPane().add(mainPanel);
                searchedFrame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Contact not found!");
            }
        }
    }
}
