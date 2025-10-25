package controller;

import model.Reservation;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class ReservationsController {
    private static List<Reservation> reservations = new ArrayList<>();

    static {
        loadReservations();
    }

    public static List<Reservation> getReservations() {
        return reservations;
    }

    public static void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public static void saveReservations() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("reservations.dat"))) {
            oos.writeObject(reservations);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadReservations() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("reservations.dat"))) {
            reservations = (List<Reservation>) ois.readObject();
        } catch (Exception e) {
            reservations = new ArrayList<>();
        }
    }
} 