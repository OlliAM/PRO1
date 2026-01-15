package application.model;

import java.util.ArrayList;

public class Uddannelse {
    private String navn;

    //Linkattributter
    private ArrayList<Hold> holdList;

    public Uddannelse(String navn) {
        this.navn = navn;
        holdList = new ArrayList<>();
    }

    public ArrayList<String> tutorOversigt() {
        ArrayList<String> tutorInfoList = new ArrayList<>();

        for(Hold hold : holdList) {
            for(Tutor tutor : hold.getTutorList()) {
                String s = "";
                s += tutor.getNavn() + "   ";
                s += this.getNavn() + "   ";
                s += tutor.getHold().getBetegnelse() + "   ";
                s += tutor.getEmail() + "   ";
                s += tutor.getHold().getHoldLeder();
                tutorInfoList.add(s);
            }
        }
        return tutorInfoList;
    }

    public Hold createHold(String betegnelse) {
        Hold hold = new Hold(betegnelse, this);
        addHold(hold);
        return hold;
    }

    public void addHold(Hold hold) {
        if(!holdList.contains(hold)) {
            holdList.add(hold);
        }
    }

    public void removeHold(Hold hold) {
        if(holdList.contains(hold)) {
            holdList.remove(hold);
        }
    }

    public String getNavn() {
        return navn;
    }

    public ArrayList<Hold> getHoldList() {
        return holdList;
    }

    @Override
    public String toString() {
        return navn;
    }
}
