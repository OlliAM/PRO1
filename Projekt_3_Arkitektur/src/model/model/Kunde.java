package model.model;

import java.util.ArrayList;

public class Kunde {
    private String navn;
    private String mobil;
    private ArrayList<Bestilling> bestillinger;

    public Kunde(String navn, String mobil) {
        this.navn = navn;
        this.mobil = mobil;
        this.bestillinger = new ArrayList<>();
    }

    protected void addBestilling(Bestilling bestilling) {
        bestillinger.add(bestilling);
    }

    public String getNavn() {
        return navn;
    }

    public String getMobil() {
        return mobil;
    }

    public ArrayList<Bestilling> getBestillinger() {
        return new ArrayList<>(bestillinger);
    }

    @Override
    public String toString() {
        String s = navn + "(" + mobil + ")";
        return s;
    }
}
