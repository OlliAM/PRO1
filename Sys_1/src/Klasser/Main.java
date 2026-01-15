package Klasser;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        Person mig = new Person("Oliver", 28);

        Skraldespand s1 = new Skraldespand("biowaste", "grøn", "stor");
        System.out.println("Skraldespanden er en " + s1.getStørrelse() + ", " + s1.getFarve() +
               " skraldespand af typen " + s1.getType());
        s1.fyld();
        s1.fyld();
        s1.tøm();
        s1.tøm();
        s1.åben();
        s1.åben();
        s1.luk();
        s1.luk();
    }
}
