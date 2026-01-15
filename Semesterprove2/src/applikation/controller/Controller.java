package applikation.controller;

import applikation.model.Antal;
import applikation.model.Funktion;
import applikation.model.Medarbejder;
import applikation.model.Vagt;
import storage.Storage;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class Controller {

    public static Vagt createVagt(String navn, LocalDateTime tidFra, LocalDateTime tidTil) {
        Vagt vagt = new Vagt(navn, tidFra, tidTil);
        Storage.addVagt(vagt);
        return vagt;
    }

    public static Funktion createFunktion(String navn) {
        Funktion funktion = new Funktion(navn);
        Storage.addFunktion(funktion);
        return funktion;
    }

    public static Medarbejder createMedarbejder(String navn, int antalTimerPrDag, LocalTime typiskMødeTid) {
        Medarbejder medarbejder = new Medarbejder(navn, antalTimerPrDag, typiskMødeTid);
        Storage.addMedarbejder(medarbejder);
        return medarbejder;
    }

    public static Antal createAntal(Vagt vagt, int antal, Funktion funktion) {
        return vagt.createAntal(antal, funktion);
    }

    public static ArrayList<Funktion> getFunktioner() {
        return Storage.getFunktioner();
    }

    public static ArrayList<Medarbejder> getMedarbejdere() {
        return Storage.getMedarbejdere();
    }

    public static ArrayList<Vagt> getVagter() {
        return Storage.getVagter();
    }

    public static void initStorage() {
        Funktion f1 = createFunktion("Filetering");
        Funktion f2 = createFunktion("Grøntsager");
        Funktion f3 = createFunktion("Sovs og tilbehør");
        Funktion f4 = createFunktion("Buffetopfyldning");

        Medarbejder m1 = createMedarbejder("Peter", 6, LocalTime.of(8,0));
        m1.addFunktion(f2);
        m1.addFunktion(f3);
        m1.addFunktion(f4);
        Medarbejder m2 = createMedarbejder("Anne", 8, LocalTime.of(8,0));
        m2.addFunktion(f2);
        m2.addFunktion(f3);
        m2.addFunktion(f4);
        Medarbejder m3 = createMedarbejder("Marie", 6, LocalTime.of(10,0));
        m3.addFunktion(f1);
        m3.addFunktion(f2);
        m3.addFunktion(f4);
        Medarbejder m4 = createMedarbejder("Torben", 8, LocalTime.of(7,0));
        m4.addFunktion(f1);
        m4.addFunktion(f3);

        Vagt ål = createVagt("Røgede ål til medarbejderne",
                LocalDateTime.of(2022,6,24,8,0),
                LocalDateTime.of(2022,24,6,12,30));
        createAntal(ål,2,f1);
        createAntal(ål,1,f2);
        createAntal(ål,1,f3);
        createAntal(ål,1,f4);
        ål.addMedarbejder(m1);
        ål.addMedarbejder(m2);
        ål.addMedarbejder(m3);
    }
}
