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
import model.Reservation;
import model.User;
import controller.OffersController;
import controller.ReservationsController;

public class BrowseOffersFrame extends JFrame {
    private JTable offerTable;
    private DefaultTableModel tableModel;
    private JButton reserveButton;
    private User client;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public BrowseOffersFrame(User client) {
        this.client = client;
        setTitle("🌍 Browse Available Offers");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 480);
        setLocationRelativeTo(null);
        setUndecorated(true); 

        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(45, 168, 232), getWidth(), getHeight(), new Color(30, 98, 194));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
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
        background.add(new JScrollPane(offerTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        reserveButton = createStyledButton("🛎 Reserve Selected Offer");
        buttonPanel.add(reserveButton);
        background.add(buttonPanel, BorderLayout.SOUTH);

        reserveButton.addActionListener((ActionEvent e) -> {
            int selectedRow = offerTable.getSelectedRow();
            if (selectedRow >= 0) {
                Offer offer = OffersController.getOffers().get(selectedRow);
                showReservationDialog(offer);
            } else {
                JOptionPane.showMessageDialog(this, "Please select an offer to reserve.");
            }
        });

        setVisible(true);
    }

    private void refreshOfferTable() {
        tableModel.setRowCount(0);
        List<Offer> offers = OffersController.getOffers();
        for (Offer offer : offers) {
            if (offer.isAvailable()) {
                tableModel.addRow(new Object[]{
                    offer.getTitle(),
                    offer.getPrice(),
                    dateFormat.format(offer.getDateDepart()),
                    dateFormat.format(offer.getDateReturn()),
                    offer.getDescription(),
                    offer.getDestination(),
                    offer.isAvailable()
                });
            }
        }
    }

    private void showReservationDialog(Offer offer) {
        JTextField departField = new JTextField(dateFormat.format(offer.getDateDepart()));
        JTextField returnField = new JTextField(dateFormat.format(offer.getDateReturn()));
        JTextField personsField = new JTextField("1");
        JTextField destinationField = new JTextField(offer.getDestination());
        destinationField.setEditable(false);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Departure (yyyy-MM-dd):")); panel.add(departField);
        panel.add(new JLabel("Return (yyyy-MM-dd):")); panel.add(returnField);
        panel.add(new JLabel("Number of Persons:")); panel.add(personsField);
        panel.add(new JLabel("Destination:")); panel.add(destinationField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Reserve Offer", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Date depart = dateFormat.parse(departField.getText());
                Date ret = dateFormat.parse(returnField.getText());
                int persons = Integer.parseInt(personsField.getText());
                String destination = destinationField.getText();
                int newId = ReservationsController.getReservations().size() + 1;
                Reservation reservation = new Reservation(newId, "Reserved", destination, depart, ret, persons, client.getId());
                ReservationsController.addReservation(reservation);
                ReservationsController.saveReservations();
                JOptionPane.showMessageDialog(this, "Reservation successful!");
            } catch (NumberFormatException | ParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        }
    }

    private void styleTable(JTable table) {
        table.setFillsViewportHeight(true);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(30, 130, 190));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        table.setSelectionBackground(new Color(60, 160, 255));
        table.setSelectionForeground(Color.WHITE);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(new Color(255, 255, 255, 230));
        button.setForeground(new Color(40, 90, 120));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255, 230));
            }
        });
        return button;
    }
}
