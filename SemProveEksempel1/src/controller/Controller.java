package controller;

import model.model.*;
import storage.Storage;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Controller {
    public static Fag createFag(String navn, String klasse) {
        Fag fag = new Fag(navn, klasse);
        Storage.addFag(fag);
        return fag;
    }

    public static Studerende createStuderende(String navn, String email) {
        Studerende studerende = new Studerende(navn, email);
        Storage.addStuderende(studerende);
        return studerende;
    }

    public static Lektion createLektion(LocalDate dato, LocalTime startTid, String lokale, Fag fag) {
        return new Lektion(dato, startTid, lokale, fag);
    }

    public static void createDeltagelser(Fag fag, Studerende studerende) {
        for(Lektion lektion : fag.getLektioner()) {
            lektion.createDeltagelse(studerende);
        }
    }

    public static ArrayList<Studerende> studerendeTilObservation(int grænse) {
        ArrayList<Studerende> studerendeTilObservation = new ArrayList<>();
        for(Studerende studerende : Storage.getStuderendeListe()) {
            if(studerende.antalFraværsLektioner() > grænse)
                studerendeTilObservation.add(studerende);
        }
        studerendeTilObservation.sort(Comparator.comparing(Studerende :: getNavn));
        return studerendeTilObservation;
    }

    public static void fraværOmgængere(String[] omgængere, ArrayList<Studerende> megetFravær, String filnavn) {
        Arrays.sort(omgængere);
        megetFravær.sort(Comparator.comparing(Studerende :: getNavn));
        try {
            String fileName = "SemProveEksempel1/src/filer/" + filnavn;
            PrintWriter printWriter = new PrintWriter(fileName);
            for(Studerende studerende : megetFravær) {
                String studNavn = studerende.getNavn();
                boolean navnIListen = false;
                int left = 0;
                int right = omgængere.length-1;
                while (!navnIListen && left <= right) {
                    int middle = (left + right) / 2;

                    if(omgængere[middle].compareTo(studNavn) == 0)
                        navnIListen = true;
                    else if(omgængere[middle].compareTo(studNavn) > 0)
                        right = middle - 1;
                    else
                        left = middle + 1;
                }
                if(navnIListen){
                    printWriter.println(studNavn + ": " + studerende.antalFraværsLektioner() + " fraværsdage");
                }
            }
            printWriter.flush();
            printWriter.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }

    public static ArrayList<Fag> getFagListe() {
        return Storage.getFagListe();
    }

    public static ArrayList<Studerende> getStuderendeListe() {
        return Storage.getStuderendeListe();
    }

    public static void initStorage() {
        // Opret studerende
        Studerende ph = createStuderende("Peter Hansen", "ph@stud.dk");
        Studerende tj = createStuderende("Tina Jensen", "tj@stud.dk");
        Studerende sp = createStuderende("Sascha Petersen", "sp@stud.dk");
        Studerende mk = createStuderende("Mikkel Fodko", "mk@stud.dk");
        Studerende lh = createStuderende("Lars Henriksen", "lh@stud.dk");
        Studerende aj = createStuderende("Anne Jørgensen", "aj@stud.dk");

        // Opret fag
        Fag pro1s = createFag("PRO1", "20S");
        Fag su1s = createFag("SU1", "20S");
        Fag db1s = createFag("DB1", "20S");

        // Tilføj lektioner til fag
        Lektion l1 = createLektion(LocalDate.of(2021, 2, 1), LocalTime.of(8, 30), "A1.32", pro1s);
        Lektion l2 = createLektion(LocalDate.of(2021, 2, 1), LocalTime.of(10, 30), "A1.32", pro1s);
        Lektion l3 = createLektion(LocalDate.of(2021, 2, 2), LocalTime.of(8, 30), "B2.10", su1s);
        Lektion l4 = createLektion(LocalDate.of(2021, 2, 2), LocalTime.of(10, 30), "B2.10", su1s);
        Lektion l5 = createLektion(LocalDate.of(2021, 2, 3), LocalTime.of(12, 30), "C1.22", db1s);
        Lektion l6 = createLektion(LocalDate.of(2021, 2, 4), LocalTime.of(14, 00), "C1.22", db1s);

        // Opret deltagelser for alle studerende i alle lektioner
        for (Fag fag : getFagListe()) {
            for (Studerende s : getStuderendeListe()) {
                createDeltagelser(fag, s);
            }
        }

        // Registrer fravær for testformål
        for (Deltagelse d : l1.getDeltagelser()) {
            if (d.getStuderende().getNavn().equals("Peter Hansen")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.SYG);
            }
            else if (d.getStuderende().getNavn().equals("Tina Jensen")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.FRAVÆR);
            }
            if (d.getStuderende().getNavn().equals("Mikkel Fodko")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.AFBUD);
            }
        }

        for (Deltagelse d : l3.getDeltagelser()) {
            if (d.getStuderende().getNavn().equals("Mikkel Fodko")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.AFBUD);
            }
        }

        for (Deltagelse d : l5.getDeltagelser()) {
            if (d.getStuderende().getNavn().equals("Anne Jørgensen")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.SYG);
            }
            if (d.getStuderende().getNavn().equals("Lars Henriksen")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.FRAVÆR);
            }
            if (d.getStuderende().getNavn().equals("Mikkel Fodko")) {
                d.setRegistreret(true);
                d.setStatus(DeltagerStatus.AFBUD);
            }
        }
    }
}
