package model.model;

import java.util.ArrayList;

public class Studerende {
    private String navn;
    private String email;
    private ArrayList<Deltagelse> deltagelser;

    public Studerende(String navn, String email) {
        this.navn = navn;
        this.email = email;
        deltagelser = new ArrayList<>();
    }

    public int antalFraværsLektioner() {
        int antalFraværsLektioner = 0;
        for(Deltagelse deltagelse : deltagelser) {
            if(deltagelse.erRegistreretFraværende())
                antalFraværsLektioner++;
        }
        return antalFraværsLektioner;
    }

    public void addDeltagelse(Deltagelse deltagelse) {
        if(!deltagelser.contains(deltagelse)) {
            deltagelser.add(deltagelse);
        }
    }

    public String getNavn() {
        return navn;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<Deltagelse> getDeltagelser() {
        return new ArrayList<>(deltagelser);
    }

    @Override
    public String toString() {
        return navn;
    }
}
