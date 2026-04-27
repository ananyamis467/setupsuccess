package org.example;

import java.util.ArrayList;
import java.util.LinkedHashSet;

//code
public class RemoveDuplicates {
    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {

        LinkedHashSet<T> uniqueItems = new LinkedHashSet<>();
        for (T item : list) {
            uniqueItems.add(item); //duplicates are automatically ignored
        }

        return new ArrayList<>(uniqueItems);
    }
}
