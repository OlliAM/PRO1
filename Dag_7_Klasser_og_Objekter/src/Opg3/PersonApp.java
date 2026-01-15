package Opg3;

public class PersonApp {
    public static void main(String[] args) {
        Person p1 = new Person("Saed", 0);
        p1.printPerson();

        System.out.println(p1.getName());
        p1.setName("Ølver");
        System.out.println(p1.getName());

        System.out.println(p1.getAddress());
        p1.setAddress("Onsholtvej 42");
        System.out.println(p1.getAddress());

        System.out.println(p1.getMonthlySalary());
        p1.setMonthlySalary(10000);
        System.out.println(p1.getMonthlySalary());

        p1.printPerson();

        System.out.println(p1.yearlySalary());
    }
}
