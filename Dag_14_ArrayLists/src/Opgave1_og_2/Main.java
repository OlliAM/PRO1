package Opgave1_og_2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(List.of("Hans", "Viggo", "Jens", "Bente", "Bent"));
        System.out.println(names.size());
        names.add(2,"Jane");
        System.out.println(names);
        names.remove(1);
        names.addFirst("Pia");
        names.add("Ib");
        names.set(2, "Hansi");
        System.out.println(names.size());
        System.out.println(names);
        for(int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i) + ": " + names.get(i).length() + " characters");
        }
        for(String name : names) {
            System.out.println(name + ": " + name.length() + " characters");
        }

    }
}
