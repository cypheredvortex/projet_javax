package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ContactClientsFrame extends JFrame {

    public ContactClientsFrame() {
        setTitle("📨 Contact Clients");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea messageArea = new JTextArea("Write your message here...");
        JButton sendButton = new JButton("Send");

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(new JScrollPane(messageArea), BorderLayout.CENTER);
        mainPanel.add(sendButton, BorderLayout.SOUTH);

        add(mainPanel);

        sendButton.addActionListener((ActionEvent e) -> {
            String message = messageArea.getText().trim();
            if (!message.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Message sent successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                messageArea.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please write a message before sending.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        setVisible(true);
    }
}
