package Opgaver;

import java.util.Scanner;

public class Opg4_og_5 {
    // Metoden skal returenre en tekststreng der beskriver hvilken institution et barn skal gå i, afhængig af barnets alder.
    // Reglerne for dette kan ses på opgavedsedlen
    //
    public static String institution(int age) throws Exception {
        String institution;
        if(age < 0) {
            throw new Exception("Negativ alder");
        }
        if(age == 0) {
            institution = "hjemme";
        }
        else if(age == 1 || age == 2) {
            institution = "i vuggestue";
        }
        else if(3 <= age && age <= 5) {
            institution = "i børnehave";
        }
        else if(6 <= age && age <= 16) {
            institution = "i skole";
        }
        else institution = "ikke i skole";
        return institution;
    }


    // Metoden skal returenre en tekststreng der beskriver hvilket gymnastikhold et barn skal gå på, afhængig af barnets alder og køn.
    // Reglerne for dette kan ses på opgavedsedlen
    //
    public static String team(boolean isBoy, int age) {
        String team;
        if(isBoy) {
            if(age < 8) team = "Young cubs";
            else team = "Cool boys";
        }
        else if(age < 8) team = "Tumbling girls";
        else team = "Spring girls";
        return team;
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Er barnet en dreng? angiv true eller false");
        boolean isBoy = scanner.nextBoolean();
        String køn;
        if(isBoy) køn = "dreng";
        else køn = "pige";

        System.out.println("Hvor gammel er barnet");
        int age = scanner.nextInt();

        String institution = institution(age);
        String team = team(isBoy, age);

        System.out.println("Barnet på " + age + " år er en " + køn + ", som går " + institution + ", og er på team " +
                team);
    }
}
