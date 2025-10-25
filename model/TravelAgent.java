package model;

import java.util.List;

public class TravelAgent extends User {
    public TravelAgent(int id, String name, String surname, String email, String password) {
        super(id, name, surname, email, password, "AGENT");
    }

    public void addOffer(List<Offer> offers, Offer offer) {
        offers.add(offer);
    }

    public void modifyOffer(Offer offer, String title, double price, String description) {
        offer.setTitle(title);
        offer.setPrice(price);
        offer.setDescription(description);
    }

    public void deleteOffer(List<Offer> offers, Offer offer) {
        offers.remove(offer);
    }

    public void manageReport(List<Report> reports, Report report) {
    }

    public void contactClient(Client client) {
    }

    public void confirmReservation(Reservation reservation) {
        reservation.setStatus("Confirmed");
    }
} 