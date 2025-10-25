package controller;

import model.Offer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.io.*;

public class OffersController {
    private static List<Offer> offers = new ArrayList<>();

    static {
        loadOffers();
        if (offers.isEmpty()) {
            offers.add(new Offer("Paris Tour", 1200.0, new Date(), new Date(), "A week in Paris", "Paris", true));
            offers.add(new Offer("Rome Adventure", 900.0, new Date(), new Date(), "Explore Rome", "Rome", true));
            saveOffers();
        }
    }

    public static List<Offer> getOffers() {
        return offers;
    }

    public static void saveOffers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("offers.dat"))) {
            oos.writeObject(offers);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadOffers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("offers.dat"))) {
            offers = (List<Offer>) ois.readObject();
        } catch (Exception e) {
            offers = new ArrayList<>();
        }
    }
} 