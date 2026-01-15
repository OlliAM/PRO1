package storage;

import application.model.Hold;
import application.model.Deltager;
import application.model.Tur;
import application.model.Badge;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<Hold> listHold = new ArrayList<>();
    private static ArrayList<Badge> listBadge = new ArrayList<>();

    public static void addHold(Hold objektHold) {
        listHold.add(objektHold);
    }

    public static void addBadge(Badge objektBadge) {
        listBadge.add(objektBadge);
    }

    public static void removeHold(Hold objektHold) {
        listHold.remove(objektHold);
    }

    public static void removeBadge(Badge objektBadge) {
        listBadge.remove(objektBadge);
    }

    public static ArrayList<Hold> getListHold() {
        return listHold;
    }

    public static ArrayList<Badge> getListBadge() {
        return listBadge;
    }
}
