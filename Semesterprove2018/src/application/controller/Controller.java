package application.controller;

import application.model.Arrangement;
import application.model.Hold;
import application.model.Tutor;
import application.model.Uddannelse;
import storage.Storage;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Controller {
    public static Uddannelse createUddannelse(String navn) {
        Uddannelse objectUddannelse = new Uddannelse(navn);
        Storage.addUddannelse(objectUddannelse);
        return objectUddannelse;
    }

    public static Tutor createTutor(String navn, String email) {
        Tutor objectTutor = new Tutor(navn, email);
        Storage.addTutor(objectTutor);
        return objectTutor;
    }

    public static Arrangement createArrangement(String titel, LocalDate dato, LocalTime startTid, LocalTime slutTid, double pris) {
        Arrangement objectArrangement = new Arrangement(titel, dato, startTid, slutTid, pris);
        Storage.addArrangement(objectArrangement);
        return objectArrangement;
    }

    public static Hold createHold(String betegnelse, Uddannelse uddannelse) {
        Hold objectHold = uddannelse.createHold(betegnelse);
        return objectHold;
    }

    public void addTutorTilHold(Hold hold, Tutor tutor) {
        hold.addTutor(tutor);
    }

    public void addArrangementTilTutor(Tutor tutor, Arrangement arrangement) {
        boolean overlap = false;
        int index = 0;
        while (!overlap && index < tutor.getArrangementList().size()) {
            Arrangement current = tutor.getArrangementList().get(index);
            if (current.harTidsoverlap(arrangement)) {
                overlap = true;
            }
            index++;
        }
        if (overlap) {
            throw new RuntimeException("Eksisterende arrangement i samme tidsrum");
        } else {
            tutor.addArrangement(arrangement);
        }
    }

    public static ArrayList<Hold> holdUdenTutorer() {
        ArrayList<Hold> holdUdenTutorer = new ArrayList<>();

        for (Uddannelse uddannelse : getListUddannelse()) {
            for (Hold hold : uddannelse.getHoldList()) {
                if (hold.getTutorList().isEmpty()) {
                    holdUdenTutorer.add(hold);
                }
            }
        }
        return holdUdenTutorer;
    }

    public static void tutorOversigtTilFil(String filnavn) {
        try {
            String fileName = "Semesterprove2018/src/application/controller/" + filnavn;
            PrintWriter printWriter = new PrintWriter(fileName);
            for(Uddannelse uddannelse : getListUddannelse()) {
                for(String tutorInfo : uddannelse.tutorOversigt()) {
                    printWriter.println(tutorInfo);
                }
            }
            printWriter.flush();
            printWriter.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public static ArrayList<Uddannelse> getListUddannelse() {
        return Storage.getListUddannelse();
    }

    public static ArrayList<Tutor> getListTutor() {
        return Storage.getListTutor();
    }

    public static ArrayList<Arrangement> getListArrangement() {
        return Storage.getListArrangement();
    }

    public static void initStorage() {
        Uddannelse dmu = createUddannelse("DMU");
        Uddannelse finoe = createUddannelse("FINØ");

        Hold s = createHold("1dmE17S", dmu);
        s.setHoldLeder("Margrethe Dybdahl");
        Hold t = createHold("1dmE17T", dmu);
        t.setHoldLeder("Kristian Dorland");
        Hold u = createHold("1dmE17U", dmu);
        u.setHoldLeder("Kell Ørhøj");
        Hold b = createHold("1fiE17B", finoe);
        b.setHoldLeder("Karen Jensen");

        Tutor AH = createTutor("Anders Hansen", "aaa@studenets.eaaa.dk");
        s.addTutor(AH);
        Tutor PJ = createTutor("Peter Jensen", "ppp@students.eaaa.dk");
        u.addTutor(PJ);
        Tutor NM = createTutor("Niels Madsen", "nnn@students.eaaa.dk");
        u.addTutor(NM);
        Tutor LA = createTutor("Lone Andersen", "lll@students.eaaa.dk");
        s.addTutor(LA);
        Tutor MM = createTutor("Mads Miller", "mmm@students.eaaa.dk");
        b.addTutor(MM);

        Arrangement rusfest = createArrangement("Rusfest", LocalDate.of(2017, 8, 31), LocalTime.of(18, 0), LocalTime.of(23, 30), 250);
        AH.addArrangement(rusfest);
        PJ.addArrangement(rusfest);
        MM.addArrangement(rusfest);
        Arrangement fodbold = createArrangement("Fodbold", LocalDate.of(2017, 8, 30), LocalTime.of(14, 0), LocalTime.of(17, 30), 100);
        NM.addArrangement(fodbold);
        Arrangement brætspil = createArrangement("Brætspil", LocalDate.of(2017, 8, 29), LocalTime.of(12, 0), LocalTime.of(16, 30), 25);
        LA.addArrangement(brætspil);
        NM.addArrangement(brætspil);
        Arrangement mindeparken = createArrangement("Mindeparken", LocalDate.of(2017, 8, 30), LocalTime.of(18, 0), LocalTime.of(22, 0), 25);
        MM.addArrangement(mindeparken);
        AH.addArrangement(mindeparken);
    }
}
