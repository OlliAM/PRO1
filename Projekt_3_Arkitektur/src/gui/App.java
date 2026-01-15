package gui;

import controller.Controller;
import model.model.Forestilling;
import model.model.Kunde;
import model.model.Plads;
import model.model.PladsType;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        initStorage();
        StartWindow.launch(StartWindow.class);
    }

    public static void initStorage() {
        Controller.createForestilling("Evita", LocalDate.of(2023,8,10),
                LocalDate.of(2023,8,20));
        Controller.createForestilling("Lykke Per", LocalDate.of(2023,9,1),
                LocalDate.of(2023,9,10));
        Controller.createForestilling("Chess", LocalDate.of(2023,8,21),
                LocalDate.of(2023,8,30));

        Controller.createKunde("Anders Hansen", "11223344");
        Controller.createKunde("Peter Jense", "12345678");
        Controller.createKunde("Niels Madsen", "12341234");

        for(int række = 1; række <= 15; række++) {
            for(int nr = 1; nr <= 20; nr++) {
                boolean grøn = ((nr < 3 || nr > 18) && række < 6) || ((nr > 2 && nr < 19) &&
                        (række > 5 && række < 11));
                boolean gul = (nr > 2 && nr < 19 ) && (række < 6);

                PladsType pladsType = PladsType.STANDARD;
                if(nr >= 8 && nr <= 12) {
                    if(række == 10) {
                        pladsType = PladsType.KØRESTOL;
                    }
                    else if(række == 11) {
                        pladsType = PladsType.EKSTRABEN;
                    }
                }

                if(grøn) {
                    Controller.createPlads(række, nr,450, pladsType);
                }
                else if(gul) {
                    Controller.createPlads(række, nr, 500, pladsType);
                }
                else {
                    Controller.createPlads(række, nr, 400, pladsType);
                }
            }
        }
    }

    public static void testPrint() {
        System.out.println("Forestillinger:");
        for(Forestilling forestilling : Controller.getForestillinger()) {
            System.out.println(forestilling);
        }
        System.out.println("________________________________________________________________________________________");

        System.out.println("Kunder:");
        for(Kunde kunde : Controller.getKunder()) {
            System.out.println(kunde);
        }
        System.out.println("________________________________________________________________________________________");

        System.out.println("Pladser:");
        for(Plads plads : Controller.getPladser()) {
            System.out.println(plads);
        }
    }
}
