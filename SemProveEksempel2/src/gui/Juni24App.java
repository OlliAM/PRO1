package gui;

import application.controller.Controller;
import application.model.Badge;
import application.model.Deltager;
import application.model.Hold;
import application.model.Tur;
import storage.Storage;

import java.time.LocalDate;

public class Juni24App {
    public static void main(String[] args) {
        initStorage();
        Hold cyklisterne = Controller.getListHold().getFirst();
        Deltager ole = Controller.getListDeltager().get(1);
        Badge badge1 = Controller.getListBadge().getFirst();
        System.out.println(ole.kmIAlt());
        System.out.println(cyklisterne.deltagerMedFlestKm());
        System.out.println(badge1.findDeltager());
        System.out.println(Controller.deltagerOversigt(cyklisterne));
        Controller.udskrivDeltagerOversigt(cyklisterne);
    }

    public static void initStorage() {
        Hold cyklisterne = Controller.createHold("Cyklisterne");
        Hold optimisterne = Controller.createHold("Optimisterne");

        Deltager anna = Controller.createDeltager("Anna", "12344321", cyklisterne);
        Deltager ole = Controller.createDeltager("Ole", "12345678", cyklisterne);
        Deltager per = Controller.createDeltager("Per", "12341234", cyklisterne);

        Tur ot1 = Controller.createTur(LocalDate.of(2024,5,15), 120, 30, ole);
        Tur ot2 = Controller.createTur(LocalDate.of(2024,5,16),60,15, ole);
        Tur op1 = Controller.createTur(LocalDate.of(2024,5,16), 90,25, per);

        Badge badge1 = Controller.createBadge("25 km på en dag");
        Badge badge2 = Controller.createBadge("2 dage i træk");
        Badge badge3 = Controller.createBadge("Hent en kollega");

        Controller.addBadgeToDeltager(ole, badge1);
        Controller.addBadgeToDeltager(per, badge1);
        Controller.addBadgeToDeltager(ole, badge2);
    }
}
