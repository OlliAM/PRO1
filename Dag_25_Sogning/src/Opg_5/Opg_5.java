package Opg_5;

import java.util.ArrayList;

public class Opg_5 {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>();
        words.add("apple");         // pp
        words.add("boookkeeper");   // ooo
        words.add("missssissippi"); // sss
        words.add("hellooo");       // ooo
        words.add("banaana");        // aa
        words.add("commiittee");     // mm, ii, tt, ee
        words.add("loooook");        // oooo
        words.add("robot");          // no match

        int[] targetAdjacentsValues = {2, 3, 4}; // Test for 2, 3, and 4 repeated characters

        for (String word : words) {
            System.out.println("Testing word: \"" + word + "\"");
            for (int targetAdjacents : targetAdjacentsValues) {
                boolean result = repeatedChars(word, targetAdjacents);
                System.out.println("  - Has " + targetAdjacents + " adjacent identical characters? " + result);
            }
            System.out.println(); // Blank line between words
        }
    }

    public static boolean repeatedChars(String s, int targetAdjacents) {
        if(s.length() < targetAdjacents)
            return false;
        boolean hasKAdjacents = false;
        int i = 0;
        while(!hasKAdjacents && i <= s.length()-targetAdjacents) {
            String result = "";
            for(int j = 0; j < targetAdjacents; j++) {
                result += s.charAt(i);
            }
            hasKAdjacents = result.equals(s.substring(i,i+targetAdjacents));
            i++;
        }
        return hasKAdjacents;
    }
}
