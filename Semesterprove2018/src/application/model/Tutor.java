package application.model;

import java.util.ArrayList;

public class Tutor {
    private String navn;
    private String email;
    private Hold hold;
    private ArrayList<Arrangement> arrangementList;

    public Tutor(String navn, String email) {
        this.navn = navn;
        this.email = email;
        arrangementList = new ArrayList<>();
    }

    public double arrangementsPris() {
        double totalPris = 0;
        for(Arrangement arrangement : arrangementList) {
            totalPris += arrangement.getPris();
        }
        return totalPris;
    }

    public void setHold(Hold hold) {
        if(this.hold != hold) {
            Hold gammelHold = this.hold;
            if(gammelHold != null) {
                gammelHold.removeTutor(this);
            }
            this.hold = hold;
            if(hold != null) {
                hold.addTutor(this);
            }
        }
    }

    public void addArrangement(Arrangement arrangement) {
        if(!arrangementList.contains(arrangement)) {
            arrangementList.add(arrangement);
        }
    }

    public void removeArrangement(Arrangement arrangement) {
        if(arrangementList.contains(arrangement)) {
            arrangementList.remove(arrangement);
        }
    }

    public String getNavn() {
        return navn;
    }

    public String getEmail() {
        return email;
    }

    public Hold getHold() {
        return hold;
    }

    public ArrayList<Arrangement> getArrangementList() {
        return arrangementList;
    }

    @Override
    public String toString() {
        return navn;
    }
}
