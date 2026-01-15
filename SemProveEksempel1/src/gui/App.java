package gui;

import controller.Controller;
import model.model.Fag;
import model.model.Lektion;
import model.model.Studerende;

import java.time.LocalDate;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Controller.initStorage();

        Fag pro1s = Controller.getFagListe().get(0);

        Lektion mestFravær = pro1s.mestFravær();
        System.out.println("Lektion med mest fravær i " + pro1s + ": " + mestFravær);

        LocalDate dato = LocalDate.of(2021, 2, 1);
        ArrayList<Studerende> syge = pro1s.sygdomPåDato(dato);
        System.out.println("Syge studerende den " + dato + ": " + syge);

        for(Studerende studerende : Controller.getStuderendeListe()) {
            System.out.println(studerende + ": " + studerende.antalFraværsLektioner());
        }

        int fraværsGrænse = 2;
        ArrayList<Studerende> tilObservation = Controller.studerendeTilObservation(fraværsGrænse);
        System.out.println("Studerende til observation (fravær > " + fraværsGrænse + "): " + tilObservation);

        String[] omgængere = {"Mikkel Fodko", "Jørgen Hansen"};

        Controller.fraværOmgængere(omgængere, Controller.studerendeTilObservation(2), "ballademagere.txt");

        StartWindow.launch(StartWindow.class);
    }
}
