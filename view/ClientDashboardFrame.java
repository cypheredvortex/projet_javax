package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import model.User;

public class ClientDashboardFrame extends JFrame {

    public ClientDashboardFrame(User user) {
        setTitle("Client Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null);
        setUndecorated(true); 

        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(56, 194, 214), getWidth(), getHeight(), new Color(60, 120, 200));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(10, 10));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        JLabel welcomeLabel = new JLabel("🧳 Welcome, Client " + user.getName(), SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(Color.WHITE);
        background.add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 20, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));

        JButton reserveCancelButton = createStyledButton("📆 Reserve / Cancel");
        JButton checkOffersButton = createStyledButton("🌍 Check Offers");
        JButton leaveReviewButton = createStyledButton("✍️ Leave Review");
        JButton makePaymentButton = createStyledButton("💳 Make Payment");

        buttonPanel.add(reserveCancelButton);
        buttonPanel.add(checkOffersButton);
        buttonPanel.add(leaveReviewButton);
        buttonPanel.add(makePaymentButton);
        background.add(buttonPanel, BorderLayout.CENTER);

        reserveCancelButton.addActionListener((ActionEvent e) -> new MyReservationsFrame(user));
        checkOffersButton.addActionListener((ActionEvent e) -> new BrowseOffersFrame(user));
        leaveReviewButton.addActionListener((ActionEvent e) -> new LeaveReviewFrame(user));
        makePaymentButton.addActionListener((ActionEvent e) -> new MakePaymentFrame(user));

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(new Color(255, 255, 255, 230));
        button.setForeground(new Color(30, 90, 120));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
            BorderFactory.createEmptyBorder(12, 25, 12, 25)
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
