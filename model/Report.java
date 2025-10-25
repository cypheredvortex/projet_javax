package model;

import java.util.Date;

public class Report implements java.io.Serializable {
    private Date date;
    private String content;
    private String title;

    public Report(Date date, String content, String title) {
        this.date = date;
        this.content = content;
        this.title = title;
    }

    public void createReport() {
    }

    public void modifyReport(String content, String title) {
        this.content = content;
        this.title = title;
    }

    public void deleteReport() {
    }

    public void consultReport() {
    }

    public Date getDate() { return date; }
    public String getContent() { return content; }
    public String getTitle() { return title; }
    public void setDate(Date date) { this.date = date; }
    public void setContent(String content) { this.content = content; }
    public void setTitle(String title) { this.title = title; }
} 