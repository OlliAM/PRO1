package Opg_3;

import Opg_1.Customer;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Customer> allCustomers = new ArrayList<>();
        allCustomers.add(new Customer("Alice"));
        allCustomers.add(new Customer("Bob"));
        allCustomers.add(new Customer("Charlie"));
        allCustomers.add(new Customer("Diana"));
        allCustomers.add(new Customer("Edward"));
        allCustomers.add(new Customer("Fiona"));
        allCustomers.add(new Customer("George"));
        allCustomers.add(new Customer("Hannah"));
        allCustomers.add(new Customer("Ian"));
        allCustomers.add(new Customer("Julia"));
        allCustomers.add(new Customer("Kevin"));

        Customer[] badCustomers = {new Customer("Bob"), new Customer("Fiona"), new Customer("Hannah")};

        System.out.println(goodCustomers(allCustomers,badCustomers));
    }

    /**
     * Returnerer en sorteret ArrayList der indeholder alle
     * customers fra l1 der ikke er i l2
     * Krav: l1 og l2 er sorterede, indeholder ikke dubletter og
     * indeholder ikke tomme pladser
     */
    public static ArrayList<Customer> goodCustomers(ArrayList<Customer> l1,
                                          Customer[] l2) {
        ArrayList<Customer> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while(i < l1.size() && j < l2.length) {
            if(l1.get(i).compareTo(l2[j]) < 0) {
                result.add(l1.get(i));
                i++;
            }
            else if(l1.get(i).compareTo(l2[j]) > 0) {
                j++;
            }
            else {
                i++;
                j++;
            }
        }

        while(i < l1.size()) {
            result.add(l1.get(i));
            i++;
        }

        return result;
    }
}
