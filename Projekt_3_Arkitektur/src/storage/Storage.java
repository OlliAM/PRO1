package storage;

import model.model.Forestilling;
import model.model.Kunde;
import model.model.Plads;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<Forestilling> forestillinger = new ArrayList<>();
    private static ArrayList<Kunde> kunder = new ArrayList<>();
    private static ArrayList<Plads> pladser = new ArrayList<>();

    public static void addForestilling(Forestilling forestilling) {
        forestillinger.add(forestilling);
    }

    public static void addKunde(Kunde kunde) {
        kunder.add(kunde);
    }

    public static void addPlads(Plads plads) {
        pladser.add(plads);
    }

    public static ArrayList<Forestilling> getForestillinger() {
        return new ArrayList<>(forestillinger);
    }

    public static ArrayList<Kunde> getKunder() {
        return new ArrayList<>(kunder);
    }

    public static ArrayList<Plads> getPladser() {
        return new ArrayList<>(pladser);
    }
}
