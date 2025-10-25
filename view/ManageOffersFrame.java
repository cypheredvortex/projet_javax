package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import model.Offer;
import controller.OffersController;

public class ManageOffersFrame extends JFrame {
    private JTable offerTable;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public ManageOffersFrame() {
        setTitle("🌍 Manage Offers");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 170, 220), getWidth(), getHeight(), new Color(30, 90, 180));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        String[] columns = {"Title", "Price", "Departure", "Return", "Description", "Destination", "Available"};
        tableModel = new DefaultTableModel(columns, 0);
        offerTable = new JTable(tableModel);
        styleTable(offerTable);
        refreshOfferTable();
        JScrollPane scrollPane = new JScrollPane(offerTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Current Offers"));
        background.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        addButton = createStyledButton("➕ Add Offer");
        editButton = createStyledButton("✏️ Edit Offer");
        deleteButton = createStyledButton("🗑️ Delete Offer");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        background.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener((ActionEvent e) -> showOfferDialog(null));
        editButton.addActionListener((ActionEvent e) -> {
            int row = offerTable.getSelectedRow();
            if (row >= 0) {
                Offer offer = OffersController.getOffers().get(row);
                showOfferDialog(offer);
            } else {
                JOptionPane.showMessageDialog(this, "Please select an offer to edit.");
            }
        });

        deleteButton.addActionListener((ActionEvent e) -> {
            int row = offerTable.getSelectedRow();
            if (row >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this offer?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    OffersController.getOffers().remove(row);
                    OffersController.saveOffers();
                    refreshOfferTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an offer to delete.");
            }
        });

        setVisible(true);
    }

    private void refreshOfferTable() {
        tableModel.setRowCount(0);
        List<Offer> offers = OffersController.getOffers();
        for (Offer offer : offers) {
            tableModel.addRow(new Object[]{
                offer.getTitle(), offer.getPrice(),
                dateFormat.format(offer.getDateDepart()),
                dateFormat.format(offer.getDateReturn()),
                offer.getDescription(), offer.getDestination(), offer.isAvailable()
            });
        }
    }

    private void showOfferDialog(Offer offer) {
        JTextField titleField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField departField = new JTextField("yyyy-MM-dd");
        JTextField returnField = new JTextField("yyyy-MM-dd");
        JTextField descriptionField = new JTextField();
        JTextField destinationField = new JTextField();
        JCheckBox availableBox = new JCheckBox("Available");

        if (offer != null) {
            titleField.setText(offer.getTitle());
            priceField.setText(String.valueOf(offer.getPrice()));
            departField.setText(dateFormat.format(offer.getDateDepart()));
            returnField.setText(dateFormat.format(offer.getDateReturn()));
            descriptionField.setText(offer.getDescription());
            destinationField.setText(offer.getDestination());
            availableBox.setSelected(offer.isAvailable());
        }

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Title:")); panel.add(titleField);
        panel.add(new JLabel("Price:")); panel.add(priceField);
        panel.add(new JLabel("Departure (yyyy-MM-dd):")); panel.add(departField);
        panel.add(new JLabel("Return (yyyy-MM-dd):")); panel.add(returnField);
        panel.add(new JLabel("Description:")); panel.add(descriptionField);
        panel.add(new JLabel("Destination:")); panel.add(destinationField);
        panel.add(new JLabel("Available:")); panel.add(availableBox);

        int result = JOptionPane.showConfirmDialog(this, panel, offer == null ? "Add Offer" : "Edit Offer", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String title = titleField.getText();
                double price = Double.parseDouble(priceField.getText());
                Date depart = dateFormat.parse(departField.getText());
                Date ret = dateFormat.parse(returnField.getText());
                String description = descriptionField.getText();
                String destination = destinationField.getText();
                boolean available = availableBox.isSelected();

                if (offer == null) {
                    Offer newOffer = new Offer(title, price, depart, ret, description, destination, available);
                    OffersController.getOffers().add(newOffer);
                } else {
                    offer.setTitle(title);
                    offer.setPrice(price);
                    offer.setDateDepart(depart);
                    offer.setDateReturn(ret);
                    offer.setDescription(description);
                    offer.setDestination(destination);
                    offer.setAvailable(available);
                }
                OffersController.saveOffers();
                refreshOfferTable();
            } catch (NumberFormatException | ParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        }
    }

    private void styleTable(JTable table) {
        table.setFillsViewportHeight(true);
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 128, 192));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(210, 210, 210));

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
        button.setForeground(new Color(30, 80, 110));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255, 240));
            }
        });
        return button;
    }
}
