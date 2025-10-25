package model;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Offer implements java.io.Serializable {
    private String title;
    private double price;
    private Date dateDepart;
    private Date dateReturn;
    private String description;
    private String destination;
    private boolean available;
    private List<String> reviews = new ArrayList<>();

    public Offer(String title, double price, Date dateDepart, Date dateReturn, String description, String destination, boolean available) {
        this.title = title;
        this.price = price;
        this.dateDepart = dateDepart;
        this.dateReturn = dateReturn;
        this.description = description;
        this.destination = destination;
        this.available = available;
    }

    public void addOffer() {
    }

    public void modifyOffer(String title, double price, String description) {
        this.title = title;
        this.price = price;
        this.description = description;
    }

    public void deleteOffer() {
    }

    public void consultOffer() {
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void addReview(String review) {
        reviews.add(review);
    }

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public Date getDateDepart() { return dateDepart; }
    public Date getDateReturn() { return dateReturn; }
    public String getDescription() { return description; }
    public String getDestination() { return destination; }
    public List<String> getReviews() { return reviews; }
    public void setTitle(String title) { this.title = title; }
    public void setPrice(double price) { this.price = price; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    public void setDateReturn(Date dateReturn) { this.dateReturn = dateReturn; }
    public void setDescription(String description) { this.description = description; }
    public void setDestination(String destination) { this.destination = destination; }
} 