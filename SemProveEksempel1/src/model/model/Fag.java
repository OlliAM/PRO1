package model.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Fag {
    private String navn;
    private String klasse;
    private ArrayList<Lektion> lektioner;

    public Fag(String navn, String klasse) {
        this.navn = navn;
        this.klasse = klasse;
        lektioner = new ArrayList<>();
    }

    public ArrayList<Studerende> sygdomPåDato(LocalDate dato) {
        ArrayList<Studerende> sygeStuderende = new ArrayList<>();
        for(Lektion lektion : lektioner) {
            if(lektion.getDato().equals(dato)) {
                for(Deltagelse deltagelse : lektion.getDeltagelser()) {
                    Studerende studerende = deltagelse.getStuderende();
                    if(deltagelse.getStatus() == DeltagerStatus.SYG && !sygeStuderende.contains(studerende))
                        sygeStuderende.add(studerende);
                }
            }
        }
        return sygeStuderende;
    }

    public Lektion mestFravær() {
        Lektion mestFravær = null;
        double højesteFravær = 0;
        for(Lektion lektion : lektioner) {
            if(lektion.getFraværsprocent() > højesteFravær)
                mestFravær = lektion;
        }
        return mestFravær;
    }

    public void addLektion(Lektion lektion) {
        if(!lektioner.contains(lektion)) {
            lektioner.add(lektion);
        }
    }

    public String getNavn() {
        return navn;
    }

    public String getKlasse() {
        return klasse;
    }

    public ArrayList<Lektion> getLektioner() {
        return new ArrayList<>(lektioner);
    }

    @Override
    public String toString() {
        return navn + " " + klasse;
    }
}
