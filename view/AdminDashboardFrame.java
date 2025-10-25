package view;

import javax.swing.*;
import java.awt.*;
import model.User;

public class AdminDashboardFrame extends JFrame {

    public AdminDashboardFrame(User user) {
        setTitle("Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 380);
        setLocationRelativeTo(null);
        setUndecorated(true); 

        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(24, 100, 171), getWidth(), getHeight(), new Color(30, 200, 190));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(10, 10));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        JLabel welcomeLabel = new JLabel("👑 Welcome, Admin " + user.getName(), SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(Color.WHITE);
        background.add(welcomeLabel, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        cardPanel.setOpaque(false);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JButton manageUsersButton = createDashboardButton("👥 Manage Users");
        JButton consultReportsButton = createDashboardButton("📊 Consult Reports");

        cardPanel.add(manageUsersButton);
        cardPanel.add(consultReportsButton);
        background.add(cardPanel, BorderLayout.CENTER);

        manageUsersButton.addActionListener(e -> new ManageUsersFrame());
        consultReportsButton.addActionListener(e -> new ConsultReportsFrame());

        setVisible(true);
    }

    private JButton createDashboardButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(255, 255, 255, 230));
        button.setForeground(new Color(30, 90, 120));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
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
