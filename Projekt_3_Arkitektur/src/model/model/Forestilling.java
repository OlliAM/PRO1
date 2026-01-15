package model.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Forestilling {
    private String navn;
    private LocalDate startDato;
    private LocalDate slutDato;
    private ArrayList<Bestilling> bestillinger;
    private boolean[][] optagedePladser;
    public Forestilling(String navn, LocalDate startDato, LocalDate slutDato) {
        this.navn = navn;
        this.startDato = startDato;
        this.slutDato = slutDato;
        bestillinger = new ArrayList<>();
        optagedePladser = new boolean[15][20];
    }

    public Bestilling createBestilling(LocalDate dato, Kunde kunde) {
        if(dato.isBefore(slutDato) && dato.isAfter(startDato)) {
            Bestilling bestilling = new Bestilling(dato, this, kunde);
            bestillinger.add(bestilling);
            return bestilling;
        }
        else {
            return null;
        }
    }

    public boolean erPladsLedig(int række, int nr, LocalDate dato) {
        if(dato.isBefore(startDato) || dato.isAfter(slutDato)) {
            return false;
        }
        return !optagedePladser[række][nr];
    }

    public void reserverPlads(Plads plads) {
        optagedePladser[plads.getRække()][plads.getNr()] = true;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDate getStartDato() {
        return startDato;
    }

    public LocalDate getSlutDato() {
        return slutDato;
    }

    public ArrayList<Bestilling> getBestillinger() {
        return new ArrayList<>(bestillinger);
    }

    @Override
    public String toString() {
            return navn + " (fra " + startDato + " til " + slutDato + ")";
    }
}
