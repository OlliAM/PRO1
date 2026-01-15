package application.controller;

import application.model.Type1;
import application.model.Type2;
import application.model.Type3;
import application.model.Type4;
import storage.Storage;

import java.util.ArrayList;

public class Controller {
    public static Type1 createType1(indsæt parametre) {
        Type1 objektType1 = new Type1(indsæt paramtre);
        Storage.addType1(objektType1);
        return objektType1;
    }

    public static Type2 createType2(indsæt parametre) {
        Type2 objektType2 = new Type2(indsæt paramtre);
        Storage.addType2(objektType2);
        return objektType2;
    }

    public static Type3 createType3(indsæt parametre) {
        Type3 objektType3 = new Type3(indsæt paramtre);
        Storage.addType3(objektType3);
        return objektType3;
    }

    public static Type4 createType4(indsæt parametre) {
        Type4 objektType4 = new Type4(indsæt paramtre);
        Storage.addType4(objektType4);
        return objektType4;
    }

    public static void removeType1(Type1 objektType1) {
        Storage.removeType1(objektType1);
    }

    public static void removeType2(Type2 objektType2) {
        Storage.removeType2(objektType2);
    }

    public static void removeType3(Type3 objektType3) {
        Storage.removeType3(objektType3);
    }

    public static void removeType4(Type4 objektType4) {
        Storage.removeType4(objektType4);
    }

    public static ArrayList<Type1> getListType1() {
        return Storage.getListType1();
    }

    public static ArrayList<Type2> getListType2() {
        return Storage.getListType2();
    }

    public static ArrayList<Type3> getListType3() {
        return Storage.getListType3();
    }

    public static ArrayList<Type4> getListType4() {
        return Storage.getListType4();
    }
}
