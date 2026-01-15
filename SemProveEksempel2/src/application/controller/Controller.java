package application.controller;

import application.model.Hold;
import application.model.Deltager;
import application.model.Tur;
import application.model.Badge;
import storage.Storage;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class Controller {
    public static ArrayList<String> deltagerOversigt(Hold hold) {
        ArrayList<String> deltagerOversigt = new ArrayList<>();
        ArrayList<Deltager> deltagere = new ArrayList<>(hold.getDeltagerList());
        System.out.println(deltagere);
        Collections.sort(deltagere);
        System.out.println(deltagere);

        for(Deltager deltager : deltagere) {
            String result = deltager.toString() + ", ";
            result += deltager.kmIAlt() + " km, badges: ";
            if(deltager.getBadgeList().isEmpty()) {
                result += "- ingen badges -";
            }
            else {
                for(Badge badge : deltager.getBadgeList()) {
                    result += badge.getBeskrivelse() + ", ";
                }
            }
            deltagerOversigt.add(result);
        }
        return deltagerOversigt;
    }

    public static void udskrivDeltagerOversigt(Hold hold) {
        try {
            String fileName = "SemProveEksempel2/src/filer/" + hold.getNavn() + "_deltagere.txt";
            PrintWriter printWriter = new PrintWriter(fileName);

            for(String s : deltagerOversigt(hold)) {
                printWriter.println(s);
            }
            printWriter.flush();
            printWriter.close();
        }
        catch (IOException e) {
            System.out.println("Filen kan ikke oprettes: " + e);
        }
    }
    public static Hold createHold(String navn) {
        Hold objektHold = new Hold(navn);
        Storage.addHold(objektHold);
        return objektHold;
    }

    public static Deltager createDeltager(String navn, String mobil, Hold hold) {
        return new Deltager(navn, mobil, hold);
    }

    public static Tur createTur(LocalDate dato, int antalMinutter, int antalKm, Deltager deltager) {
        return deltager.createTur(dato, antalMinutter, antalKm);
    }

    public static Badge createBadge(String beskrivelse) {
        Badge objektBadge = new Badge(beskrivelse);
        Storage.addBadge(objektBadge);
        return objektBadge;
    }

    public static void addBadgeToDeltager(Deltager deltager, Badge badge) {
        deltager.addBadge(badge);
    }

    public static void removeHold(Hold objektHold) {
        Storage.removeHold(objektHold);
    }

    public static void removeDeltager(Hold hold, Deltager deltager) {
        hold.removeDeltager(deltager);
    }

    public static void removeTur(Deltager deltager, Tur tur) {
        deltager.removeTur(tur);
    }

    public static void removeBadge(Badge objektBadge) {
        for(Deltager deltager : objektBadge.getDeltagerList()) {
            objektBadge.removeDeltager(deltager);
        }
        Storage.removeBadge(objektBadge);
    }

    public static ArrayList<Hold> getListHold() {
        return Storage.getListHold();
    }

    public static ArrayList<Deltager> getListDeltager() {
        ArrayList<Deltager> deltagerList = new ArrayList<>();
        for(Hold hold : getListHold()) {
            for(Deltager deltager : hold.getDeltagerList()) {
                if(!deltagerList.contains(deltager)) {
                    deltagerList.add(deltager);
                }
            }
        }
        return deltagerList;
    }

    public static ArrayList<Tur> getListTur() {
        ArrayList<Tur> turList = new ArrayList<>();
        for(Deltager deltager : getListDeltager()) {
            for(Tur tur : deltager.getTurList()) {
                if(!turList.contains(tur)) {
                    turList.add(tur);
                }
            }
        }
        return turList;
    }

    public static ArrayList<Badge> getListBadge() {
        return Storage.getListBadge();
    }
}
