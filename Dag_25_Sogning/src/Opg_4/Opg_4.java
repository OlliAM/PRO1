package Opg_4;

import java.util.ArrayList;

public class Opg_4 {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>();
        words.add("apple");
        words.add("banana");
        words.add("grape");
        words.add("pineapple");
        words.add("apricot");
        words.add("berry");

        String target = "app";

        ArrayList<Integer> indices = findAllIndices(words, target);

        System.out.println("Indices where \"" + target + "\" appears:");
        System.out.println(indices);
    }

    public static ArrayList<Integer> findAllIndices(ArrayList<String> list, String target) {
        ArrayList<Integer> indices = new ArrayList<>();
        for(int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if(s.contains(target)) {
                indices.add(i);
            }
        }
        return indices;
    }
}
