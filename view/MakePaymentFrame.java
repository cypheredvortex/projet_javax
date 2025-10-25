package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import model.Reservation;
import model.Payment;
import model.User;
import controller.ReservationsController;

public class MakePaymentFrame extends JFrame {
    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private JTextField amountField;
    private JButton payButton;
    private User client;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public MakePaymentFrame(User client) {
        this.client = client;
        setTitle("💳 Make a Payment");
        setSize(800, 480);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 180, 220), getWidth(), getHeight(), new Color(60, 130, 200));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        String[] columns = {"ID", "Status", "Destination", "Departure", "Return", "Persons"};
        tableModel = new DefaultTableModel(columns, 0);
        reservationTable = new JTable(tableModel);
        styleTable(reservationTable);
        refreshReservationTable();
        JScrollPane scrollPane = new JScrollPane(reservationTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Your Reservations"));
        background.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setOpaque(false);

        amountField = new JTextField(10);
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        amountField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JLabel amountLabel = new JLabel("💰 Amount:");
        amountLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        amountLabel.setForeground(Color.WHITE);

        payButton = createStyledButton("✅ Pay Now");

        bottomPanel.add(amountLabel);
        bottomPanel.add(amountField);
        bottomPanel.add(payButton);
        background.add(bottomPanel, BorderLayout.SOUTH);

        payButton.addActionListener((ActionEvent e) -> {
            int selectedRow = reservationTable.getSelectedRow();
            if (selectedRow >= 0) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    int reservationId = (int) tableModel.getValueAt(selectedRow, 0);
                    List<Reservation> reservations = ReservationsController.getReservations();
                    for (Reservation r : reservations) {
                        if (r.getId() == reservationId) {
                            Payment payment = new Payment(reservationId, amount, new Date());
                            payment.processPayment();
                            JOptionPane.showMessageDialog(this, "Payment successful!");
                            amountField.setText("");
                            break;
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid amount.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a reservation to pay for.");
            }
        });

        setVisible(true);
    }

    private void refreshReservationTable() {
        tableModel.setRowCount(0);
        List<Reservation> reservations = ReservationsController.getReservations();
        for (Reservation r : reservations) {
            if (r.getClientId() == client.getId()) {
                tableModel.addRow(new Object[]{
                    r.getId(),
                    r.getStatus(),
                    r.getDestination(),
                    dateFormat.format(r.getDateDepart()),
                    dateFormat.format(r.getDateReturn()),
                    r.getNumberOfPersons()
                });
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
