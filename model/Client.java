package model;

import java.util.List;

public class Client extends User {
    public Client(int id, String name, String surname, String email, String password) {
        super(id, name, surname, email, password, "CLIENT");
    }

    public void makeReservation(List<Reservation> reservations, Reservation reservation) {
        reservations.add(reservation);
    }

    public void cancelReservation(Reservation reservation) {
        reservation.setStatus("Cancelled");
    }

    public boolean checkAvailability(Offer offer) {
        return offer.isAvailable();
    }

    public void consultOffers(List<Offer> offers) {
    }

    public void writeReview(Offer offer, String review) {
        offer.addReview(review);
    }

    public void fillForm(String formData) {
    }

    public void makePayment(Payment payment) {
        payment.processPayment();
    }
} 