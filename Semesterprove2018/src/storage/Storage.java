package storage;

import application.model.Arrangement;
import application.model.Tutor;
import application.model.Uddannelse;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<Uddannelse> listUddannelse = new ArrayList<>();
    private static ArrayList<Tutor> listTutor = new ArrayList<>();
    private static ArrayList<Arrangement> listArrangement = new ArrayList<>();

    public static void addUddannelse(Uddannelse objektUddannelse) {
        listUddannelse.add(objektUddannelse);
    }

    public static void addTutor(Tutor objektTutor) {
        listTutor.add(objektTutor);
    }

    public static void addArrangement(Arrangement objektArrangement) {
        listArrangement.add(objektArrangement);
    }

    public static ArrayList<Uddannelse> getListUddannelse() {
        return listUddannelse;
    }

    public static ArrayList<Tutor> getListTutor() {
        return listTutor;
    }

    public static ArrayList<Arrangement> getListArrangement() {
        return listArrangement;
    }
}
