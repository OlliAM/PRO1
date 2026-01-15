package Opg3;

public class Person {
    private String name;
    private String address;
    private double monthlySalary;
    private final String slave = "Saed";
    private int antalVirksomheder;

    public Person(String name, int antalVirksomheder) {
        this.name = name;
        this.antalVirksomheder = antalVirksomheder;
    }

    public double yearlySalary() {
        double yearlySalary = monthlySalary * 12;
        yearlySalary += yearlySalary * 0.025;
        return yearlySalary;
    }

    public void nyAnsættelse() {
        antalVirksomheder++;

    }

    public String getSlave() {
        return slave;
    }

    public int getAntalVirksomheder() {
        return antalVirksomheder;
    }

    public void setAntalVirksomheder(int antalVirksomheder) {
        this.antalVirksomheder = antalVirksomheder;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(double salary) {
        this.monthlySalary = salary;
    }

    public void printPerson() {
        System.out.println("Navn: " + name);
        System.out.println("Adresse: " + address);
        System.out.println("Månedsløn: " + monthlySalary);
        System.out.println("Slave: " + slave);
    }




}
