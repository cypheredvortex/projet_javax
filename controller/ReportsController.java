package controller;

import model.Report;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.io.*;

public class ReportsController {
    private static List<Report> reports = new ArrayList<>();

    static {
        loadReports();
        if (reports.isEmpty()) {
            reports.add(new Report(new Date(), "Monthly sales report", "Sales Report"));
            reports.add(new Report(new Date(), "Customer feedback summary", "Feedback Report"));
            saveReports();
        }
    }

    public static List<Report> getReports() {
        return reports;
    }

    public static void saveReports() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("reports.dat"))) {
            oos.writeObject(reports);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadReports() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("reports.dat"))) {
            reports = (List<Report>) ois.readObject();
        } catch (Exception e) {
            reports = new ArrayList<>();
        }
    }
} 