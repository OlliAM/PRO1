package Opgave_5.Model;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

/**
 * Repræsenterer et kollegie, som kan have flere boliger tilknyttet.
 */
public class Kollegie {
    private String navn;
    private String adresse;
    private ArrayList<Bolig> boliger;

    /**
     * Opretter et kollegie med navn og adresse.
     * @param navn Kollegiets navn
     * @param adresse Kollegiets adresse
     */
    public Kollegie(String navn, String adresse) {
        this.navn = navn;
        this.adresse = adresse;
        boliger = new ArrayList<>();
    }

    /**
     * Opretter og tilføjer en ny bolig til kollegiet.
     * @param kvm Antal kvadratmeter
     * @param adresse Boligens adresse
     * @param prisPrMåned Månedlig husleje
     * @return Den oprettede bolig
     */
    public Bolig createBolig(int kvm, String adresse, int prisPrMåned) {
        Bolig bolig = new Bolig(kvm, adresse, prisPrMåned, this);
        boliger.add(bolig);
        return bolig;
    }

    /**
     * Tilføjer en bolig til kollegiet, hvis den ikke allerede findes.
     * @param bolig Boligen der skal tilføjes
     */
    public void addBolig(Bolig bolig) {
        if(!boliger.contains(bolig)) {
            boliger.add(bolig);
            bolig.setKollegie(this);
        }
    }

    /**
     * Fjerner en bolig fra kollegiet og fjerner kollegiet fra boligen.
     * @param bolig Boligen der skal fjernes
     */
    public void removeBolig(Bolig bolig) {
        if(boliger.contains(bolig)) {
            boliger.remove(bolig);
            bolig.setKollegie(null);
        }
    }

    /**
     * Returnerer det samlede antal lejeaftaler for alle boliger.
     * @return Antal lejeaftaler
     */
    public int getAntalLejeaftaler() {
        int antalLejeaftaler = 0;
        for(Bolig bolig : boliger) {
            antalLejeaftaler += bolig.getLejeaftaler().size();
        }
        return antalLejeaftaler;
    }

    /**
     * Beregner gennemsnitligt antal dage for afsluttede lejeaftaler.
     * @return Gennemsnitligt antal dage
     */
    public double gennemsnitligAntalDage() {
        double antalDage = 0;
        double antalLejeaftaler = 0;
        for(Bolig bolig : boliger) {
            for(Lejeaftale lejeaftale : bolig.getLejeaftaler()) {
                if(lejeaftale.getTilDato() != null) {
                    antalDage += lejeaftale.getFraDato().until(lejeaftale.getTilDato(), ChronoUnit.DAYS);
                    antalLejeaftaler++;
                }
            }
        }
        return antalLejeaftaler > 0 ? antalDage/antalLejeaftaler : 0;
    }

    public ArrayList<Bolig> getBoliger() {
        return new ArrayList<>(boliger);
    }

    public String getNavn() {
        return navn;
    }

    public void setNavn(String navn) {
        this.navn = navn;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
}
