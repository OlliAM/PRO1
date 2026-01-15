package Opgaver;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Madpakker {
    public static class Kid {
        int age;

        public Kid(int age) {
            this.age = age;
        }
    }

    public static int avgAge(ArrayList<Kid> kids) {
        int totalAge = 0;
        int totalKids = 0;
        for (Kid kid : kids) {
            totalAge += kid.age;
            totalKids++;
        }
        return totalAge / totalKids;
    }

    public static int farMadpakke(ArrayList<Kid> kids) {
        int totalSmurt = 0;
        for (Kid kid : kids) {
            if (kid.age < 10) {
                totalSmurt += 400;
            }
        }
        return totalSmurt;
    }

    public static int kidsMadpakke(ArrayList<Kid> kids) {
        int totalSmurt = 0;
        int overTen = 0;
        for (Kid kid : kids) {
            if (kid.age > 9) {
                overTen += 1;
                totalSmurt += 400;
            }
        }
        return totalSmurt / overTen;
    }


    public static void main(String[] args) {
        Kid kid1 = new Kid(6);
        Kid kid2 = new Kid(6);
        Kid kid3 = new Kid(8);
        Kid kid4 = new Kid(15);
        Kid kid5 = new Kid(16);
        Kid kid6 = new Kid(18);
        ArrayList<Kid> kids = new ArrayList<Kid>() {
            {
                add(kid1);
                add(kid2);
                add(kid3);
                add(kid4);
                add(kid5);
                add(kid6);
            }
        };
        System.out.println("Gennemsnitlig alder for børnene: " + avgAge(kids));
        System.out.println("Antal madpakker, som far har smurt: " + farMadpakke(kids));
        System.out.println("Antal madpakker, som børnene hver har smurt: " + kidsMadpakke(kids));
    }
}
