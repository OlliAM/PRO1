package Opgave_5.Model;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Repræsenterer en bolig, som kan have tilknyttede lejeaftaler og et kollegie.
 */
public class Bolig {
    private int kvm;
    private String adresse;
    private int prisPrMåned;
    private Kollegie kollegie;
    private ArrayList<Lejeaftale> lejeaftaler = new ArrayList<>();

    public Bolig(int kvm, String adresse, int prisPrMåned, Kollegie kollegie) {
        this.kvm = kvm;
        this.adresse = adresse;
        this.prisPrMåned = prisPrMåned;
        this.kollegie = kollegie;
    }

    public Kollegie getKollegie() {
        return kollegie;
    }

    /**
     * Opdaterer boligens kollegie og tilføjer/fjerner den korrekt i kollegiets liste.
     *
     * @param nytKollegie Det nye kollegie (eller null)
     */
    public void setKollegie(@NotNull Kollegie nytKollegie) {
        if (kollegie != nytKollegie) {
            kollegie.removeBolig(this);
            kollegie = nytKollegie;
            kollegie.addBolig(this);
        }
    }

    public ArrayList<Lejeaftale> getLejeaftaler() {
        return new ArrayList<>(lejeaftaler);
    }

    /**
     * Opretter en ny lejeaftale til denne bolig.
     *
     * @param fraDato Startdato for lejeaftalen
     * @return Lejeaftalen der blev oprettet
     */
    public Lejeaftale createLejeaftale(LocalDate fraDato) {
        Lejeaftale lejeaftale = new Lejeaftale(fraDato, this);
        lejeaftaler.add(lejeaftale);
        return lejeaftale;
    }

    /**
     * Opsiger en lejeaftale ved at sætte en slutdato.
     *
     * @param lejeaftale Lejeaftalen der skal opsiges
     * @param tilDato    Dato for fraflytning
     */
    public void opsigLejeaftale(@NotNull Lejeaftale lejeaftale, LocalDate tilDato) {
        if (lejeaftale.getTilDato() == null) {
            lejeaftale.setTilDato(tilDato);
        }
    }

    // Getters/setters for boligdata

    public int getKvm() {
        return kvm;
    }

    public void setKvm(int kvm) {
        this.kvm = kvm;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getPrisPrMåned() {
        return prisPrMåned;
    }

    public void setPrisPrMåned(int prisPrMåned) {
        this.prisPrMåned = prisPrMåned;
    }
}
