package storage;

import application.model.Type1;
import application.model.Type2;
import application.model.Type3;
import application.model.Type4;

import java.util.ArrayList;

public class Storage {
    private static ArrayList<Type1> listType1 = new ArrayList<>();
    private static ArrayList<Type2> listType2 = new ArrayList<>();
    private static ArrayList<Type3> listType3 = new ArrayList<>();
    private static ArrayList<Type4> listType4 = new ArrayList<>();

    public static void addType1(Type1 objektType1) {
        listType1.add(objektType1);
    }

    public static void addType2(Type2 objektType2) {
        listType2.add(objektType2);
    }

    public static void addType3(Type3 objektType3) {
        listType3.add(objektType3);
    }

    public static void addType4(Type4 objektType4) {
        listType4.add(objektType4);
    }

    public static void removeType1(Type1 objektType1) {
        listType1.remove(objektType1);
    }

    public static void removeType2(Type2 objektType2) {
        listType2.remove(objektType2);
    }

    public static void removeType3(Type3 objektType3) {
        listType3.remove(objektType3);
    }

    public static void removeType4(Type4 objektType4) {
        listType4.remove(objektType4);
    }

    public static ArrayList<Type1> getListType1() {
        return listType1;
    }

    public static ArrayList<Type2> getListType2() {
        return listType2;
    }

    public static ArrayList<Type3> getListType3() {
        return listType3;
    }

    public static ArrayList<Type4> getListType4() {
        return listType4;
    }
}
