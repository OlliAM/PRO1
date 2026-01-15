package gui;

import application.controller.Controller;
import application.model.Uddannelse;

public class Main {
    public static void main(String[] args) {
        Controller.initStorage();
        System.out.println(Controller.holdUdenTutorer());

        for(Uddannelse uddannelse : Controller.getListUddannelse()) {
            System.out.println("Tutoroversigt for " + uddannelse.getNavn() + ":");
            for(String s : uddannelse.tutorOversigt()) {
                System.out.println(s);
            }
        }

        Controller.tutorOversigtTilFil("JonesErGay");
    }
}
