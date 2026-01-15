package Opgave_5;

import Opgave_5.Model.*;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        // Opret kollegie
        Kollegie kollegie = new Kollegie("Solhøj Kollegiet", "Solvej 12");

        // Opret boliger
        Bolig bolig1 = kollegie.createBolig(50, "Solvej 12A", 4500);
        Bolig bolig2 = kollegie.createBolig(45, "Solvej 12B", 4000);

        // Opret lejere
        Lejer lejer1 = new Lejer("Anna", "Datamatiker");
        Lejer lejer2 = new Lejer("Mikkel", "Ingeniør");
        Lejer lejer3 = new Lejer("Sara", "Lærer");

        // Opret lejeaftaler
        Lejeaftale lejeaftale1 = bolig1.createLejeaftale(LocalDate.of(2022, 1, 1));
        lejeaftale1.setLejere(lejer1, lejer2);
        bolig1.opsigLejeaftale(lejeaftale1, LocalDate.of(2023, 1, 1));

        Lejeaftale lejeaftale2 = bolig2.createLejeaftale(LocalDate.of(2021, 3, 1));
        lejeaftale2.setLejere(lejer3, null);
        bolig2.opsigLejeaftale(lejeaftale2, LocalDate.of(2023, 3, 1));

        // Ekstra lejeaftale uden opsigelse (stadig aktiv)
        Lejeaftale lejeaftale3 = bolig1.createLejeaftale(LocalDate.of(2024, 5, 1));
        lejeaftale3.setLejere(lejer3, lejer1); // Reuse af lejere

        // Udskriv antal lejeaftaler
        System.out.println("Antal lejeaftaler i kollegiet: " + kollegie.getAntalLejeaftaler());

        // Udskriv gennemsnitlig antal dage (kun afsluttede lejeaftaler)
        System.out.println("Gennemsnitlig antal dage for afsluttede lejeaftaler: " + kollegie.gennemsnitligAntalDage());

        // Test fjernelse af bolig
        kollegie.removeBolig(bolig2);
        System.out.println("Antal boliger efter fjernelse: " + kollegie.getBoliger().size());

        // Tilføj bolig igen og test om duplikat undgås
        kollegie.addBolig(bolig2);
        kollegie.addBolig(bolig2); // Forsøger at tilføje igen
        System.out.println("Antal boliger efter gensyn: " + kollegie.getBoliger().size());

        // Test setKollegie i bolig
        bolig2.setKollegie(null);
        System.out.println("Kollegie på bolig2 efter fjernelse: " + bolig2.getKollegie());
    }
}

