package sortering.measure;

import sortering.model.Customer;

import java.util.ArrayList;

public class SortMethods {
    
    public static void bubbleSort(String[] array) {
        for(int i = array.length -1 ; i >= 0; i--) {
            for(int j = 0; j < i; j++) {
                if(array[j].compareTo(array[j+1]) > 0) {
                    swap(array, j, j+1);
                }
            }
        }
    }
    
    public static void insertionSort(String[] array) {        
        for (int i = 1; i < array.length; i++) {
            String next = array[i];
            int j = i;
            boolean found = false;
            while (!found && j > 0) {
                if (next.compareTo(array[j - 1]) >= 0) {
                    found = true;
                } else {
                    array[j] = array[j - 1];
                    j--;
                }
            }
            array[j] = next;
        }
    }

    public static void insertionSort(ArrayList<Customer> list) {
        for (int i = 1; i < list.size(); i++) {
            Customer next = list.get(i);
            int j = i;
            boolean found = false;
            while (!found && j > 0) {
                if (next.compareTo(list.get(j - 1)) >= 0) {
                    found = true;
                } else {
                    list.set(j, list.get(j - 1));
                    j--;
                }
            }
            list.set(j,next);
        }
    }
    public static void selectionSort(String[] array) {
        for (int i = 0; i < array.length; i++) {
            int minPos = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j].compareTo(array[minPos]) < 0) {
                    minPos = j;
                }

            }
            swap(array, i, minPos);
        }
    }

    public static void selectionSort(ArrayList<Customer> list) {
        for (int i = 0; i < list.size(); i++) {
            int minPos = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j).compareTo(list.get(minPos)) < 0) {
                    minPos = j;
                }

            }
            swap(list, i, minPos);
        }
    }

    public static void swap(String[] list, int i, int j) {
        String iValue = list[i];
        list[i] = list[j];
        list[j] = iValue;
    }

    public static void swap(ArrayList<Customer> list, int i, int j) {
        Customer iValue = list.get(i);
        list.set(i, list.get(j));
        list.set(j, iValue);
    }
    
}
