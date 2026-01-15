package application.model;

import java.util.ArrayList;

public class Hold {
    private String betegnelse;
    private String holdLeder;
    private Uddannelse uddannelse;
    private ArrayList<Tutor> tutorList;

    public Hold(String betegnelse, Uddannelse uddannelse) {
        this.betegnelse = betegnelse;
        this.uddannelse = uddannelse;
        uddannelse.addHold(this);
        tutorList = new ArrayList<>();
    }

    public double arrangementsPris() {
        double totalPris = 0;
        ArrayList<Arrangement> arrangementer = getArrangementer();
        for(Arrangement arrangement : arrangementer) {
            totalPris += arrangement.getPris();
        }
        return totalPris;
    }

    public boolean harTidsoverlap(Arrangement arrangement) {
        boolean overlap = false;
        int index = 0;
        ArrayList<Arrangement> arrangementer = getArrangementer();

        while(!overlap && index < arrangementer.size()) {
            Arrangement current = arrangementer.get(index);
            if(current.harTidsoverlap(arrangement)) {
                overlap = true;
            }
            index++;
        }
        return overlap;
    }

    public ArrayList<Arrangement> getArrangementer() {
        ArrayList<Arrangement> arrangementer = new ArrayList<>();
        for(Tutor tutor : tutorList) {
            for(Arrangement arrangement : tutor.getArrangementList()) {
                if(!arrangementer.contains(arrangement)) {
                    arrangementer.add(arrangement);
                }
            }
        }
        return arrangementer;
    }

    public void setUddannelse(Uddannelse uddannelse) {
        Uddannelse gamleUddannelse = this.uddannelse;
        gamleUddannelse.removeHold(this);
        uddannelse.addHold(this);
        this.uddannelse = uddannelse;
    }

    public void addTutor(Tutor tutor) {
        if(!tutorList.contains(tutor)){
            tutorList.add(tutor);
            tutor.setHold(this);
        }
    }

    public void removeTutor(Tutor tutor) {
        if(tutorList.contains(tutor)) {
            tutorList.remove(tutor);
            tutor.setHold(null);
        }
    }

    public String getBetegnelse() {
        return betegnelse;
    }

    public String getHoldLeder() {
        return holdLeder;
    }

    public void setHoldLeder(String holdLeder) {
        this.holdLeder = holdLeder;
    }

    public Uddannelse getUddannelse() {
        return uddannelse;
    }

    public ArrayList<Tutor> getTutorList() {
        return tutorList;
    }

    @Override
    public String toString() {
        return betegnelse;
    }
}
