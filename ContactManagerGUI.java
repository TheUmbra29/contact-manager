import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ContactManagerGUI extends JFrame {
    private ContactManager contactManager;
    private DefaultListModel<String> listModel;
    private JList<String> contactList;
    private JTextField nameField;
    private JTextField phoneField;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private int selectedIndex = -1;

    public ContactManagerGUI() {
        contactManager = new ContactManager("contactos.txt");
        initializeUI();
        loadContactsToList();
    }

    private void initializeUI() {
        setTitle("Gestor de Contactos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de entrada de datos
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("Nombre:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Teléfono:"));
        phoneField = new JTextField();
        inputPanel.add(phoneField);

        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addButton = new JButton("Agregar");
        updateButton = new JButton("Modificar");
        deleteButton = new JButton("Eliminar");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);

        // Lista de contactos
        listModel = new DefaultListModel<>();
        contactList = new JList<>(listModel);
        JScrollPane listScrollPane = new JScrollPane(contactList);

        // Agregar componentes al panel principal
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(listScrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Configurar eventos
        setupEventHandlers();
    }

    private void setupEventHandlers() {
        addButton.addActionListener(e -> addContact());
        
        updateButton.addActionListener(e -> updateContact());
        
        deleteButton.addActionListener(e -> deleteContact());
        
        contactList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedIndex = contactList.getSelectedIndex();
                if (selectedIndex != -1) {
                    Contact contact = contactManager.getContacts().get(selectedIndex);
                    nameField.setText(contact.getName());
                    phoneField.setText(contact.getPhone());
                    updateButton.setEnabled(true);
                    deleteButton.setEnabled(true);
                }
            }
        });
        
        // Guardar contactos al cerrar la ventana
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                contactManager.saveContacts();
            }
        });
    }

    private void addContact() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", 
                                         "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        contactManager.addContact(name, phone);
        loadContactsToList();
        clearFields();
    }

    private void updateContact() {
        if (selectedIndex == -1) return;
        
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", 
                                         "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        contactManager.updateContact(selectedIndex, name, phone);
        loadContactsToList();
        clearFields();
        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);
        selectedIndex = -1;
    }

    private void deleteContact() {
        if (selectedIndex == -1) return;
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de que desea eliminar este contacto?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            contactManager.removeContact(selectedIndex);
            loadContactsToList();
            clearFields();
            updateButton.setEnabled(false);
            deleteButton.setEnabled(false);
            selectedIndex = -1;
        }
    }

    private void loadContactsToList() {
        listModel.clear();
        for (Contact contact : contactManager.getContacts()) {
            listModel.addElement(contact.getName() + " - " + contact.getPhone());
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ContactManagerGUI gui = new ContactManagerGUI();
            gui.setVisible(true);
        });
    }
}