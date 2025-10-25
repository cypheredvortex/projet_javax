package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import model.User;


public class AgentDashboardFrame extends JFrame {

    public AgentDashboardFrame(User user) {
        setTitle("Agent Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(34, 193, 195), getWidth(), getHeight(), new Color(45, 106, 253));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(10, 10));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        JLabel welcomeLabel = new JLabel("🛫 Welcome, Agent " + user.getName(), SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(Color.WHITE);
        background.add(welcomeLabel, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JButton manageOffersButton = createDashboardButton("🌍 Manage Offers");
        JButton manageReportsButton = createDashboardButton("📋 Manage Reservations");
        JButton contactClientsButton = createDashboardButton("📨 Contact Clients");

        cardPanel.add(manageOffersButton);
        cardPanel.add(manageReportsButton);
        cardPanel.add(contactClientsButton);
        background.add(cardPanel, BorderLayout.CENTER);

        manageOffersButton.addActionListener((ActionEvent e) -> new ManageOffersFrame());
        manageReportsButton.addActionListener((ActionEvent e) -> new ManageReservationsFrame());
        contactClientsButton.addActionListener((ActionEvent e) -> new ContactClientsFrame());

        setVisible(true);
    }

    private JButton createDashboardButton(String text) {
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
