package applikation.model;

import java.time.LocalTime;
import java.util.ArrayList;

public class Medarbejder {
    private String navn;
    private int antalTimerPrDag;
    private LocalTime typiskMødeTid;
    private ArrayList<Vagt> vagter = new ArrayList<>();
    private ArrayList<Funktion> funktioner = new ArrayList<>();

    public Medarbejder(String navn, int antalTimerPrDag, LocalTime typiskMødeTid) {
        this.navn = navn;
        this.antalTimerPrDag = antalTimerPrDag;
        this.typiskMødeTid = typiskMødeTid;
    }

    public void addVagt(Vagt vagt) {
        if(!vagter.contains(vagt)) {
            boolean ensVagt = false;
            int i = 0;

            while(!ensVagt && i < vagter.size()) {
                Vagt currentVagt = vagter.get(i);
                if(vagt.getTidFra().isBefore(currentVagt.getTidTil()) && currentVagt.getTidFra().isBefore(vagt.getTidTil())) {
                    ensVagt = true;
                }
                i++;
            }
            if(!ensVagt) {
                vagter.add(vagt);
                vagt.addMedarbejder(this);
            }
            else {
                throw new RuntimeException(navn + " har allerede en vagt inde for dette tidsrum");
            }
        }
    }

    public void addFunktion(Funktion funktion) {
        if(!funktioner.contains(funktion)) {
            funktioner.add(funktion);
        }
    }

    public String getNavn() {
        return navn;
    }

    public int getAntalTimerPrDag() {
        return antalTimerPrDag;
    }

    public LocalTime getTypiskMødeTid() {
        return typiskMødeTid;
    }

    public ArrayList<Vagt> getVagter() {
        return new ArrayList<>(vagter);
    }

    public ArrayList<Funktion> getFunktioner() {
        return new ArrayList<>(funktioner);
    }
}
