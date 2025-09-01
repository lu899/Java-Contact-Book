public class Contact {
    private String name;
    private String email;
    private String phone;

    Contact(String name, String email, String phone){
        this.email = email;
        this.phone = phone;
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }

    @Override
    public String toString(){
        return "Name: " + name + "\nPhone: " + phone + "\nEmail: " + email; 
    }

    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Contact contact = (Contact) obj;
        return getName().equalsIgnoreCase(contact.getName()) &&
               getEmail().equalsIgnoreCase(contact.getEmail()) &&
               getPhone().equals(contact.getPhone());
    }
}
