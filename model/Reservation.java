package model;

import java.util.Date;

public class Reservation implements java.io.Serializable {
    private int id;
    private String status;
    private String destination;
    private Date dateDepart;
    private Date dateReturn;
    private int numberOfPersons;
    private int clientId;

    public Reservation(int id, String status, String destination, Date dateDepart, Date dateReturn, int numberOfPersons, int clientId) {
        this.id = id;
        this.status = status;
        this.destination = destination;
        this.dateDepart = dateDepart;
        this.dateReturn = dateReturn;
        this.numberOfPersons = numberOfPersons;
        this.clientId = clientId;
    }

    public void cancelReservation() {
        this.status = "Cancelled";
    }

    public int getId() { return id; }
    public String getStatus() { return status; }
    public String getDestination() { return destination; }
    public Date getDateDepart() { return dateDepart; }
    public Date getDateReturn() { return dateReturn; }
    public int getNumberOfPersons() { return numberOfPersons; }
    public int getClientId() { return clientId; }
    public void setId(int id) { this.id = id; }
    public void setStatus(String status) { this.status = status; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    public void setDateReturn(Date dateReturn) { this.dateReturn = dateReturn; }
    public void setNumberOfPersons(int numberOfPersons) { this.numberOfPersons = numberOfPersons; }
    public void setClientId(int clientId) { this.clientId = clientId; }
} 