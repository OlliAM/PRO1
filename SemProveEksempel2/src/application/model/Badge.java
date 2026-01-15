package application.model;

import java.util.ArrayList;

public class Badge {
    private String beskrivelse;

    //Linkattributter
    private ArrayList<Deltager> deltagerList;

    public Badge(String beskrivelse) {
        this.beskrivelse = beskrivelse;
        deltagerList = new ArrayList<>();
    }

    public Deltager findDeltager() {
        Deltager deltager = null;
        if(!deltagerList.isEmpty()) {
            deltager = deltagerList.getFirst();
        }
        return deltager;
    }

    public void addDeltager(Deltager deltager) {
        if(!deltagerList.contains(deltager)) {
            deltagerList.add(deltager);
            deltager.addBadge(this);
        }
    }

    public void removeDeltager(Deltager deltager) {
        if(deltagerList.contains(deltager)) {
            deltagerList.remove(deltager);
            deltager.removeBadge(this);
        }
    }

    public String getBeskrivelse() {
        return beskrivelse;
    }

    public ArrayList<Deltager> getDeltagerList() {
        return deltagerList;
    }
}
