package ui;

import dao.ContactDAO;
import model.Contact;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class ContactBookUI extends JFrame {

    private JTextField nameField, phoneField, emailField, searchField;
    private JTable table;
    private DefaultTableModel model;
    private ContactDAO dao = new ContactDAO();

    public ContactBookUI() {

        setTitle("Contact Book Management System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        // ================= ADD PANEL =================
        JPanel addPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add Contact"));

        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        searchField = new JTextField();

        nameField.setFont(font);
        phoneField.setFont(font);
        emailField.setFont(font);
        searchField.setFont(font);

        addPanel.add(new JLabel("Name"));
        addPanel.add(new JLabel("Phone"));
        addPanel.add(new JLabel("Email"));
        addPanel.add(new JLabel(""));

        addPanel.add(nameField);
        addPanel.add(phoneField);
        addPanel.add(emailField);

        JButton addBtn = new JButton("Add");
        addPanel.add(addBtn);

        // ================= SEARCH PANEL =================
        JPanel searchPanel = new JPanel(new BorderLayout(10, 10));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Contact"));

        searchPanel.add(searchField, BorderLayout.CENTER);

        JButton searchBtn = new JButton("Search");
        JButton refreshBtn = new JButton("Refresh");

        JPanel searchBtns = new JPanel();
        searchBtns.add(searchBtn);
        searchBtns.add(refreshBtn);

        searchPanel.add(searchBtns, BorderLayout.EAST);

        // ================= TOP WRAPPER =================
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(addPanel, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // ================= TABLE =================
        model = new DefaultTableModel(
                new Object[]{"ID", "Name", "Phone", "Email"}, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Contacts List"));
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);

        // ================= BOTTOM PANEL =================
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JButton deleteBtn = new JButton("Delete");

        JPanel actionPanel = new JPanel();
        actionPanel.add(deleteBtn);

        JLabel statusLabel = new JLabel(" Ready");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());

        bottomPanel.add(actionPanel, BorderLayout.WEST);
        bottomPanel.add(statusLabel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // ================= ACTIONS (UNCHANGED) =================
        addBtn.addActionListener(e -> addContact());
        deleteBtn.addActionListener(e -> deleteContact());
        refreshBtn.addActionListener(e -> {
            clearFields();
            loadContacts();
        });
        searchBtn.addActionListener(e -> searchContacts());

        loadContacts();
        setVisible(true);
    }


    private void addContact() {
        try {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and Phone required");
                return;
            }

            dao.addContact(new Contact(name, phone, email));
            loadContacts();

            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");

        } catch (SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "Phone already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteContact() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        try {
            int id = (int) model.getValueAt(row, 0);
            dao.deleteContact(id);
            loadContacts();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void searchContacts() {
        try {
        	String keyword = searchField.getText().trim();

        	if (keyword.isEmpty()) {
        	    keyword = nameField.getText().trim();
        	}


            model.setRowCount(0);

            List<Contact> list = dao.searchContacts(keyword); // ✅ CORRECT

            for (Contact c : list) {
                model.addRow(new Object[]{
                    c.getId(),
                    c.getName(),
                    c.getPhone(),
                    c.getEmail()
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Search failed");
        }
    }


    private void loadContacts() {

        new SwingWorker<List<Contact>, Void>() {

            @Override
            protected List<Contact> doInBackground() throws Exception {
                return dao.getAllContacts();
            }

            @Override
            protected void done() {
                try {
                    List<Contact> list = get();
                    model.setRowCount(0);

                    for (Contact c : list) {
                        model.addRow(new Object[]{
                                c.getId(),
                                c.getName(),
                                c.getPhone(),
                                c.getEmail()
                        });
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(
                            ContactBookUI.this,
                            "Refresh failed"
                    );
                }
            }

        }.execute();
    }
    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        searchField.setText("");
    }


    public static void main(String[] args) {
        new ContactBookUI();
    }
}
