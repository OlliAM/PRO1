package sortering.measure;

import sortering.model.Customer;

import java.util.ArrayList;
import java.util.Arrays;

public class SortTester {

    public static void main(String[] args) {

        int testSize = 10;
        ArrayList<String> bigList = ListGenerator.generateString(testSize, 15);
        String[] bigArray1 = bigList.toArray(new String[0]);
        String[] bigArray2 = bigList.toArray(new String[0]);
        String[] bigArray3 = bigList.toArray(new String[0]);

        System.out.println(bigList);
        System.out.println("_____________________________________________________________________________________");

        System.out.println(String.format("BubbleSort (%d) -- Total time in milliseconds: %d",
                testSize, Measurer.durationMilliSeconds()));
        String[] s = {"Erna", "Elly", "Laurits", "Bertha", "Christian",
                "August", "Marius", "John", "Tove", "Poul", "Torkild"};
        ArrayList<Customer> customers = new ArrayList<>();

        for (int i = 0; i < s.length; i++) {
            String firstName = s[i];
            String lastName = "Lastname" + (char)('A' + i); // Just placeholder last names like LastnameA, LastnameB...
            int age = 20 + i; // Age from 20 and up

            customers.add(new Customer(firstName, lastName, age));
        }
        // Bubble Sort Test
        String[] bubbleList = s.clone();
        SortMethods.bubbleSort(bubbleList);
        System.out.println(Arrays.toString(bubbleList));
        System.out.println("_____________________________________________________________________________");
        Measurer.start();
        SortMethods.bubbleSort(bigArray1);
        Measurer.stop();

        // Insertion Sort Test

        String[] insertionList = s.clone();
        ArrayList<Customer> insertCustomerList = new ArrayList<>(customers);
        SortMethods.insertionSort(insertionList);
        SortMethods.insertionSort(insertCustomerList);

        System.out.println(Arrays.toString(insertionList));
        System.out.println(insertCustomerList);
        Measurer.start();
        SortMethods.insertionSort(bigArray2);
        Measurer.stop();
        System.out.println(String.format("InsertionSort (%d) -- Total time in milliseconds: %d", 
                testSize, Measurer.durationMilliSeconds()));
        System.out.println("__________________________________________________________________________________________");

        // Selection Sort Test
        String[] selectionList = s.clone();
        ArrayList<Customer> selectCustomerList = new ArrayList<>(customers);

        SortMethods.selectionSort(selectionList);
        SortMethods.selectionSort(selectCustomerList);

        System.out.println(Arrays.toString(selectionList));
        System.out.println(selectCustomerList);

        Measurer.start();
        SortMethods.selectionSort(bigArray3);
        Measurer.stop();
        System.out.println(String.format("SelectionSort (%d) -- Total time in milliseconds: %d", 
                testSize, Measurer.durationMilliSeconds()));
    }


}
