package Opgave_5.Model;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Repræsenterer en lejeaftale til en bolig med to (eller én) lejere.
 */
public class Lejeaftale {
    private LocalDate fraDato;
    private LocalDate tilDato;
    private Bolig bolig;
    private ArrayList<Lejer> lejere;

    protected Lejeaftale(LocalDate fraDato, Bolig bolig) {
        this.fraDato = fraDato;
        this.bolig = bolig;
        lejere = new ArrayList<>();
    }

    /**
     * Sætter én eller to lejere på lejeaftalen.
     *
     * @param lejer1 Første lejer
     */

    public void setLejere(Lejer lejer1) {
        ArrayList<Lejer> lejere = new ArrayList<>();
        lejere.add(lejer1);
        this.lejere = lejere;
    }

    /**
     * Sætter én eller to lejere på lejeaftalen.
     *
     * @param lejer1 Første lejer
     * @param lejer2 Anden lejer
     */
    public void setLejere(Lejer lejer1, Lejer lejer2) {
        ArrayList<Lejer> lejere = new ArrayList<>();
        lejere.add(lejer1);
        lejere.add(lejer2);
        this.lejere = lejere;
    }

    public ArrayList<Lejer> getLejere() {
        return new ArrayList<>(lejere);
    }

    public Bolig getBolig() {
        return bolig;
    }

    public LocalDate getFraDato() {
        return fraDato;
    }

    public void setFraDato(LocalDate fraDato) {
        this.fraDato = fraDato;
    }

    public LocalDate getTilDato() {
        return tilDato;
    }

    public void setTilDato(LocalDate tilDato) {
        this.tilDato = tilDato;
    }
}
