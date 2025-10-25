package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import model.*;
import controller.AuthController;

public class ManageUsersFrame extends JFrame {
    private JTable userTable;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;

    public ManageUsersFrame() {
        setTitle("👥 Manage Users");
        setSize(800, 480);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 180, 220), getWidth(), getHeight(), new Color(40, 100, 180));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        String[] columns = {"ID", "Name", "Surname", "Email", "Role"};
        tableModel = new DefaultTableModel(columns, 0);
        userTable = new JTable(tableModel);
        styleTable(userTable);
        refreshUserTable();

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registered Users"));
        background.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        addButton = createStyledButton("➕ Add");
        editButton = createStyledButton("✏️ Edit");
        deleteButton = createStyledButton("🗑️ Delete");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        background.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener((ActionEvent e) -> showUserDialog(null));

        editButton.addActionListener((ActionEvent e) -> {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow >= 0) {
                User user = AuthController.getUsers().get(selectedRow);
                showUserDialog(user);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a user to edit.");
            }
        });

        deleteButton.addActionListener((ActionEvent e) -> {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this user?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    AuthController.getUsers().remove(selectedRow);
                    AuthController.saveUsers();
                    refreshUserTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a user to delete.");
            }
        });

        setVisible(true);
    }

    private void refreshUserTable() {
        tableModel.setRowCount(0);
        List<User> users = AuthController.getUsers();
        for (User user : users) {
            tableModel.addRow(new Object[]{user.getId(), user.getName(), user.getSurname(), user.getEmail(), user.getRole()});
        }
    }

    private void showUserDialog(User user) {
        JTextField nameField = new JTextField();
        JTextField surnameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField passwordField = new JTextField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"ADMIN", "AGENT", "CLIENT"});

        if (user != null) {
            nameField.setText(user.getName());
            surnameField.setText(user.getSurname());
            emailField.setText(user.getEmail());
            passwordField.setText(user.getPassword());
            roleBox.setSelectedItem(user.getRole());
        }

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Name:")); panel.add(nameField);
        panel.add(new JLabel("Surname:")); panel.add(surnameField);
        panel.add(new JLabel("Email:")); panel.add(emailField);
        panel.add(new JLabel("Password:")); panel.add(passwordField);
        panel.add(new JLabel("Role:")); panel.add(roleBox);

        int result = JOptionPane.showConfirmDialog(this, panel, user == null ? "Add User" : "Edit User", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String surname = surnameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String role = (String) roleBox.getSelectedItem();

            if (user == null) {
                int newId = AuthController.getUsers().size() + 1;
                User newUser = switch (role) {
                    case "ADMIN" -> new Administrator(newId, name, surname, email, password);
                    case "AGENT" -> new TravelAgent(newId, name, surname, email, password);
                    default -> new Client(newId, name, surname, email, password);
                };
                AuthController.getUsers().add(newUser);
            } else {
                user.setName(name);
                user.setSurname(surname);
                user.setEmail(email);
                user.setPassword(password);
                user.setRole(role);
            }
            AuthController.saveUsers();
            refreshUserTable();
        }
    }

    private void styleTable(JTable table) {
        table.setFillsViewportHeight(true);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 128, 192));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        table.setSelectionBackground(new Color(60, 160, 255));
        table.setSelectionForeground(Color.WHITE);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(255, 255, 255, 240));
        button.setForeground(new Color(30, 90, 120));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(Color.WHITE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255, 240));
            }
        });
        return button;
    }
}
