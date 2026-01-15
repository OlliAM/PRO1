package controller;

import model.model.*;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    public static Bestilling opretBestillingMedPladser(Forestilling forestilling, Kunde kunde, LocalDate dato,
                                                       ArrayList<Plads> pladser) {
        ArrayList<Plads> ledigePladser = new ArrayList<>();
        Bestilling bestilling = null;
        for(Plads plads : pladser) {
            boolean pladsErLedig = forestilling.erPladsLedig(plads.getRække(), plads.getNr(), dato);
            if(pladsErLedig) {
                ledigePladser.add(plads);
            }
        }
        if(!ledigePladser.isEmpty()) {
            bestilling = forestilling.createBestilling(dato,kunde);
            for(Plads plads : ledigePladser) {
                bestilling.addPlads(plads);
                forestilling.reserverPlads(plads);
            }
        }
        return bestilling;
    }

    public static Forestilling createForestilling(String navn, LocalDate startDato, LocalDate slutDato) {
        Forestilling forestilling = new Forestilling(navn, startDato, slutDato);
        Storage.addForestilling(forestilling);
        return forestilling;
    }

    public static Kunde createKunde(String navn, String mobil) {
        Kunde kunde = new Kunde(navn, mobil);
        Storage.addKunde(kunde);
        return kunde;
    }

    public static Plads createPlads(int række, int nr, int pris, PladsType pladsType) {
        Plads plads = new Plads(række, nr, pris, pladsType);
        Storage.addPlads(plads);
        return plads;
    }

    public static ArrayList<Forestilling> getForestillinger() {
        return new ArrayList<>(Storage.getForestillinger());
    }

    public static ArrayList<Kunde> getKunder() {
        return new ArrayList<>(Storage.getKunder());
    }

    public static ArrayList<Plads> getPladser() {
        return new ArrayList<>(Storage.getPladser());
    }
}
