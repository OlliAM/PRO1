package Opg_1;

import java.util.ArrayList;
import java.util.Collections;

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

        // Shuffle the list to make it random
        Collections.shuffle(allCustomers);

        // Split into two lists
        ArrayList<Customer> list1 = new ArrayList<>(allCustomers.subList(0, 7));  // 7 customers
        Collections.sort(list1);
        ArrayList<Customer> list2 = new ArrayList<>(allCustomers.subList(7, 11)); // 4 customers
        Collections.sort(list2);

        System.out.println(mergeCustomers(list1, list2));
    }

    public static ArrayList<Customer> mergeCustomers(ArrayList<Customer> l1, ArrayList<Customer> l2) {
        ArrayList<Customer> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while(i < l1.size() && j < l2.size()) {
            if(l1.get(i).compareTo(l2.get(j)) < 0) {
                result.add(l1.get(i));
                i++;
            }
            else {
                result.add(l2.get(j));
                j++;
            }
        }

        while(i < l1.size()) {
            result.add(l1.get(i));
            i++;
        }

        while(j < l2.size()) {
            result.add(l2.get(j));
            j++;
        }

        return result;
    }
}
