package Opgave_4;

public class Hund {
    private String navn;
    private Boolean stamtavle;
    private int pris;
    private Race race;

    public Hund(String navn, Boolean stamtavle, int pris, Race race) {
        this.navn = navn;
        this.stamtavle = stamtavle;
        this.pris = pris;
        this.race = race;
    }

    public String getNavn() {
        return navn;
    }

    public Boolean getStamtavle() {
        return stamtavle;
    }

    public int getPris() {
        return pris;
    }

    public Race getRace() {
        return race;
    }
}
