package storage;

import model.model.Fag;
import model.model.Studerende;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<Fag> fagListe = new ArrayList<>();
    private static ArrayList<Studerende> studerendeListe = new ArrayList<>();

    public static void addFag(Fag fag){
        fagListe.add(fag);
    }

    public static ArrayList<Fag> getFagListe() {
        return fagListe;
    }

    public static void addStuderende(Studerende studerende) {
        studerendeListe.add(studerende);
    }

    public static ArrayList<Studerende> getStuderendeListe() {
        return studerendeListe;
    }
}
