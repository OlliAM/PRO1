package applikation.model;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;

public class Vagt {
    private String navn;
    private LocalDateTime tidFra;
    private LocalDateTime tidTil;

    //Linkattributter
    ArrayList<Medarbejder> medarbejdere = new ArrayList<>();
    ArrayList<Antal> antal = new ArrayList<>();

    public Vagt(String navn, LocalDateTime tidFra, LocalDateTime tidTil) {
        this.navn = navn;
        this.tidFra = tidFra;
        this.tidTil = tidTil;
    }

    public void addMedarbejder(Medarbejder medarbejder) {
        if(!medarbejdere.contains(medarbejder)) {
            medarbejdere.add(medarbejder);
            medarbejder.addVagt(this);
        }
    }

    public Antal createAntal(int antal, Funktion funktion) {
        Antal nyAntal = new Antal(antal, funktion);
        this.antal.add(nyAntal);
        return nyAntal;
    }

    public Medarbejder findMedarbejder(LocalTime tidspunkt, int antalTimer) {
        boolean found = false;
        int i = 0;
        Medarbejder result = null;

        while(!found && i < medarbejdere.size()) {
            Medarbejder current = medarbejdere.get(i);
            if(current.getTypiskMødeTid().equals(tidspunkt) && current.getAntalTimerPrDag() == antalTimer) {
                result = current;
                found = true;
            }
        }
        return result;
    }

    public int beregnTimeForbrug() {
        int antalMedarbejdere = medarbejdere.size();
        double varighed = tidFra.until(tidTil, ChronoUnit.HOURS);
        return (int) Math.ceil(antalMedarbejdere * varighed);
    }

    public int antalMedarbejdereMedFunktion(Funktion funktion) {
        int antal = 0;
        for(Medarbejder medarbejder : medarbejdere) {
            if(medarbejder.getFunktioner().contains(funktion)) {
                antal++;
            }
        }
        return antal;
    }

    public Medarbejder[] skalAdviseresOmMødetid() {
        Medarbejder[] result = new Medarbejder[medarbejdere.size()];
        int i = 0;

        for(Medarbejder medarbejder : medarbejdere) {
            if(medarbejder.getTypiskMødeTid().isAfter(tidFra.toLocalTime())) {
                result[i] = medarbejder;
                i++;
            }
        }
        return Arrays.copyOf(result, i);
    }

    public String status() {
        boolean ikkeNokRessourcer = false;
        int i = 0;
        while(!ikkeNokRessourcer && i < antal.size()) {
            Antal currentAntal = antal.get(i);
            Funktion currentFunktion = currentAntal.getFunktion();
            if(antalMedarbejdereMedFunktion(currentFunktion) != currentAntal.getAntal()) {
                ikkeNokRessourcer = true;
            }
            i++;
        }

        if(ikkeNokRessourcer) {
            return "Manglende ressourcer";
        }
        else {
            return "Ressourcer tildelt";
        }
    }

    public String getNavn() {
        return navn;
    }

    public LocalDateTime getTidFra() {
        return tidFra;
    }

    public LocalDateTime getTidTil() {
        return tidTil;
    }

    public ArrayList<Medarbejder> getMedarbejdere() {
        return new ArrayList<>(medarbejdere);
    }

    public ArrayList<Antal> getAntal() {
        return new ArrayList<>(antal);
    }
}
