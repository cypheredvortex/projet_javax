package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;
import model.Report;
import controller.ReportsController;

public class ConsultReportsFrame extends JFrame {
    private JTable reportTable;
    private DefaultTableModel tableModel;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public ConsultReportsFrame() {
        setTitle("📊 Consult Reports");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setUndecorated(true); 

        JPanel background = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(30, 144, 255), getWidth(), getHeight(), new Color(0, 180, 220));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setContentPane(background);

        String[] columns = {"Title", "Date", "Content"};
        tableModel = new DefaultTableModel(columns, 0);
        reportTable = new JTable(tableModel);
        styleTable(reportTable);
        refreshReportTable();

        JScrollPane scrollPane = new JScrollPane(reportTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        background.add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void refreshReportTable() {
        tableModel.setRowCount(0);
        List<Report> reports = ReportsController.getReports();
        for (Report r : reports) {
            tableModel.addRow(new Object[]{r.getTitle(), dateFormat.format(r.getDate()), r.getContent()});
        }
    }

    private void styleTable(JTable table) {
        table.setFillsViewportHeight(true);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(0, 128, 192));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(220, 220, 220));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        table.setSelectionBackground(new Color(255, 255, 255, 160));
        table.setSelectionForeground(new Color(30, 60, 90));
    }
}
