package org.example;

import java.util.ArrayList;

//driver
public class App {

    public static void main(String[] args) {

        //example 1: empty list 
        ArrayList<Integer> empty = new ArrayList<>();
        System.out.println("Empty list:          " + RemoveDuplicates.removeDuplicates(empty));

        //example 2: no duplicates 
        ArrayList<Integer> noDupes = new ArrayList<>();
        noDupes.add(1);
        noDupes.add(2);
        noDupes.add(3);
        System.out.println("No duplicates:       " + RemoveDuplicates.removeDuplicates(noDupes));

        //example 3: string duplicates 
        ArrayList<String> strings = new ArrayList<>();
        strings.add("A");
        strings.add("A");
        strings.add("B");
        System.out.println("Strings with dupes:  " + RemoveDuplicates.removeDuplicates(strings));

        //example 4: integer duplicates 
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(1);
        numbers.add(3);
        numbers.add(3);
        numbers.add(5);
        numbers.add(5);
        System.out.println("Numbers with dupes:  " + RemoveDuplicates.removeDuplicates(numbers));
    }
}
