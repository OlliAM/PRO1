package model.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Lektion {
    private LocalDate dato;
    private LocalTime startTid;
    private String lokale;
    private ArrayList<Deltagelse> deltagelser;

    public Lektion(LocalDate dato, LocalTime startTid, String lokale, Fag fag) {
        this.dato = dato;
        this.startTid = startTid;
        this.lokale = lokale;
        this.deltagelser = new ArrayList<>();
        fag.addLektion(this);
    }

    public Deltagelse createDeltagelse(Studerende studerende) {
        Deltagelse deltagelse = new Deltagelse(studerende, this);
        deltagelser.add(deltagelse);
        return deltagelse;
    }

    public double getFraværsprocent() {
        double antalFraværende = 0;
        for(Deltagelse deltagelse : deltagelser) {
            if(deltagelse.erRegistreretFraværende())
                antalFraværende++;
        }
        return deltagelser.size()/antalFraværende;
    }

    public LocalDate getDato() {
        return dato;
    }

    public LocalTime getStartTid() {
        return startTid;
    }

    public String getLokale() {
        return lokale;
    }

    public ArrayList<Deltagelse> getDeltagelser() {
        return new ArrayList<>(deltagelser);
    }

    @Override
    public String toString() {
        return dato + " " + startTid + " " + lokale;
    }
}
