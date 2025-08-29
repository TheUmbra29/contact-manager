import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private List<Contact> contacts;
    private String filename;

    public ContactManager(String filename) {
        this.filename = filename;
        this.contacts = new ArrayList<>();
        loadContacts();
    }

    public void addContact(String name, String phone) {
        contacts.add(new Contact(name, phone));
        saveContacts();
    }

    public void removeContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
            saveContacts();
        }
    }

    public void updateContact(int index, String name, String phone) {
        if (index >= 0 && index < contacts.size()) {
            Contact contact = contacts.get(index);
            contact.setName(name);
            contact.setPhone(phone);
            saveContacts();
        }
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    private void loadContacts() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    contacts.add(new Contact(parts[0], parts[1]));
                }
            }
        } catch (IOException e) {
            // El archivo no existe aún, se creará al guardar
        }
    }

    public void saveContacts() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Contact contact : contacts) {
                writer.println(contact.toString());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar contactos: " + e.getMessage());
        }
    }
}