package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import model.Offer;
import model.Reservation;
import model.User;
import controller.OffersController;
import controller.ReservationsController;

public class LeaveReviewFrame extends JFrame {
    private JTable offerTable;
    private DefaultTableModel tableModel;
    private JTextArea reviewArea;
    private JButton submitButton;
    private User client;

    public LeaveReviewFrame(User client) {
        this.client = client;
        setTitle("✍️ Leave a Review");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(60, 180, 220), getWidth(), getHeight(), new Color(30, 120, 180));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        String[] columns = {"Title", "Destination"};
        tableModel = new DefaultTableModel(columns, 0);
        offerTable = new JTable(tableModel);
        styleTable(offerTable);
        refreshOfferTable();
        JScrollPane tableScroll = new JScrollPane(offerTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Your Past Offers"));
        background.add(tableScroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Your Review"));

        reviewArea = new JTextArea(4, 60);
        reviewArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        reviewArea.setWrapStyleWord(true);
        reviewArea.setLineWrap(true);
        reviewArea.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));

        submitButton = createStyledButton("✅ Submit Review");
        bottomPanel.add(new JScrollPane(reviewArea), BorderLayout.CENTER);
        bottomPanel.add(submitButton, BorderLayout.SOUTH);

        background.add(bottomPanel, BorderLayout.SOUTH);

        submitButton.addActionListener((ActionEvent e) -> {
            int selectedRow = offerTable.getSelectedRow();
            if (selectedRow >= 0) {
                String offerTitle = (String) tableModel.getValueAt(selectedRow, 0);
                List<Offer> offers = OffersController.getOffers();
                for (Offer offer : offers) {
                    if (offer.getTitle().equals(offerTitle)) {
                        offer.addReview(reviewArea.getText());
                        JOptionPane.showMessageDialog(this, "Thank you for your review!");
                        reviewArea.setText("");
                        break;
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an offer to review.");
            }
        });

        setVisible(true);
    }

    private void refreshOfferTable() {
        tableModel.setRowCount(0);
        List<Reservation> reservations = ReservationsController.getReservations();
        Set<String> addedTitles = new HashSet<>();
        for (Reservation r : reservations) {
            if (r.getClientId() == client.getId()) {
                List<Offer> offers = OffersController.getOffers();
                for (Offer offer : offers) {
                    if (offer.getDestination().equals(r.getDestination()) && !addedTitles.contains(offer.getTitle())) {
                        tableModel.addRow(new Object[]{offer.getTitle(), offer.getDestination()});
                        addedTitles.add(offer.getTitle());
                    }
                }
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
        button.setForeground(new Color(20, 80, 120));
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
