package Klasser;

public class Person {
    int alder;
    String name;

    public Person(String name, int alder) {
        this.name = name;
        this.alder = alder;
        System.out.println("My name is " + name + " and my age is " + alder);
    }
}
