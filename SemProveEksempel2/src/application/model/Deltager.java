package application.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Deltager implements Comparable<Deltager> {
    private String navn;
    private String mobil;

    //Linkattributter
    private ArrayList<Tur> turList;
    private ArrayList<Badge> badgeList;

    public Deltager(String navn, String mobil, Hold hold) {
        this.navn = navn;
        this.mobil = mobil;
        hold.addDeltager(this);
        turList = new ArrayList<>();
        badgeList = new ArrayList<>();
    }

    public int kmIAlt() {
        int kmIAlt = 0;
        for(Tur tur : turList) {
            kmIAlt += tur.getAntalKm();
        }
        return kmIAlt;
    }

    public Tur createTur(LocalDate dato, int antalMinutter, int antalKm) {
        Tur tur = new Tur(dato, antalMinutter, antalKm, this);
        turList.add(tur);
        return tur;
    }

    public void removeTur(Tur tur) {
        if(turList.contains(tur)) {
            turList.remove(tur);
        }
    }

    public void addBadge(Badge badge) {
        if(!badgeList.contains(badge)) {
            badgeList.add(badge);
            badge.addDeltager(this);
        }
    }

    public void removeBadge(Badge badge) {
        if(badgeList.contains(badge)) {
            badgeList.remove(badge);
            badge.removeDeltager(this);
        }
    }

    public String getNavn() {
        return navn;
    }

    public String getMobil() {
        return mobil;
    }

    public ArrayList<Tur> getTurList() {
        return turList;
    }

    public ArrayList<Badge> getBadgeList() {
        return badgeList;
    }

    @Override
    public String toString() {
        return navn + " " + mobil;
    }

    @Override
    public int compareTo(Deltager other) {
        return Integer.compare(other.kmIAlt(), kmIAlt());
    }
}
