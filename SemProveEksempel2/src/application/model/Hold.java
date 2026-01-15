package application.model;

import java.util.ArrayList;

public class Hold {
    private String navn;

    //Linkattributter
    private ArrayList<Deltager> deltagerList;

    public Hold(String navn) {
        this.navn = navn;
        deltagerList = new ArrayList<>();
    }

    public Deltager deltagerMedFlestKm() {
        Deltager flestKm = null;
        for(Deltager deltager : deltagerList) {
            if(flestKm == null || deltager.kmIAlt() > flestKm.kmIAlt()) {
                flestKm = deltager;
            }
        }
        return flestKm;
    }

    public ArrayList<Badge> holdBadges() {
        ArrayList<Badge> holdBadges = new ArrayList<>();
        for(Deltager deltager : deltagerList) {
            for(Badge badge : deltager.getBadgeList()) {
                if(!holdBadges.contains(badge)) {
                    holdBadges.add(badge);
                }
            }
        }
        return holdBadges;
    }

    public ArrayList<Deltager> hurtigeDeltagere(int minutMax, int kmMin) {
        ArrayList<Deltager> hurtigeDeltagere = new ArrayList<>();
        for(Deltager deltager : deltagerList) {
            int i = 0;
            boolean fundet = false;

            while(i < deltager.getTurList().size() || !fundet) {
                Tur tur = deltager.getTurList().get(i);
                if(tur.getAntalKm() >= kmMin && tur.getAntalMinutter() <= minutMax) {
                    fundet = true;
                    hurtigeDeltagere.add(deltager);
                }
            }
        }
        return hurtigeDeltagere;
    }

    public void addDeltager(Deltager deltager) {
        if(!deltagerList.contains(deltager)) {
            deltagerList.add(deltager);
        }
    }

    public void removeDeltager(Deltager deltager) {
        if(deltagerList.contains(deltager)) {
            deltagerList.remove(deltager);
        }
    }

    public String getNavn() {
        return navn;
    }

    public ArrayList<Deltager> getDeltagerList() {
        return deltagerList;
    }
}
