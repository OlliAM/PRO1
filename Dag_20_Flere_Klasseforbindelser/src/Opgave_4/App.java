package Opgave_4;

import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) {
        Hund h1 = new Hund("Belki", false, 100000000, Race.LAGOTTO_ROMAGNOLO);
        Hund h2 = new Hund("hund2", false, 1000, Race.BOKSER);
        Hund h3 = new Hund("hund3", false, 4000, Race.PUDDEL);
        Hund h4 = new Hund("hund4", true, 10000, Race.BOKSER);
        Hund h5 = new Hund("hund5", false, 7000, Race.TERRIER);
        ArrayList<Hund> hunde = new ArrayList<>();
        Collections.addAll(hunde, h1, h2, h3, h4, h5);

        System.out.println("Samlet pris for Lagottoer: " + samletPris(hunde, Race.LAGOTTO_ROMAGNOLO));
        System.out.println("Samlet pris for Boksere: " + samletPris(hunde, Race.BOKSER));
        System.out.println("Samlet pris for Pudler: " + samletPris(hunde, Race.PUDDEL));
        System.out.println("Samlet pris for Terriere: " + samletPris(hunde, Race.TERRIER));

    }

    public static int samletPris(ArrayList<Hund> hunde, Race race) {
        int samletPris = 0;
        for(Hund hund : hunde) {
            if(hund.getRace() == race) {
                samletPris += hund.getPris();
            }
        }
        return samletPris;
    }
}
