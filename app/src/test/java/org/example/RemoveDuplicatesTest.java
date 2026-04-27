package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

//tests
public class RemoveDuplicatesTest {

    private <T> ArrayList<T> listOf(T... items) {
        return new ArrayList<>(Arrays.asList(items));
    }

    @Test
    void testEmptyList() {
        ArrayList<Integer> input    = new ArrayList<>();
        ArrayList<Integer> expected = new ArrayList<>();

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testSingleElement() {
        ArrayList<Integer> input    = listOf(1);
        ArrayList<Integer> expected = listOf(1);

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testNoDuplicates() {
        ArrayList<Integer> input    = listOf(1, 2, 3);
        ArrayList<Integer> expected = listOf(1, 2, 3);

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testStringDuplicates() {
        ArrayList<String> input    = listOf("A", "A", "B");
        ArrayList<String> expected = listOf("A", "B");

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testIntegerDuplicates() {
        ArrayList<Integer> input    = listOf(1, 1, 3, 3, 5, 5);
        ArrayList<Integer> expected = listOf(1, 3, 5);

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testAllSameElements() {
        ArrayList<String> input    = listOf("X", "X", "X", "X");
        ArrayList<String> expected = listOf("X");

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testOrderIsPreserved() {
        //3 appears first, then 1, then 2 — that order must be kept
        ArrayList<Integer> input    = listOf(3, 1, 2, 3, 1);
        ArrayList<Integer> expected = listOf(3, 1, 2);

        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void testOriginalListIsUnchanged() {
        ArrayList<Integer> input  = listOf(1, 1, 2);
        ArrayList<Integer> before = new ArrayList<>(input); // snapshot

        RemoveDuplicates.removeDuplicates(input);

        //input should still look exactly like it did before call
        assertEquals(before, input);
    }

    @Test
    void testReturnedListSize() {
        ArrayList<Integer> input  = listOf(4, 4, 4, 5, 6, 6);
        ArrayList<Integer> result = RemoveDuplicates.removeDuplicates(input);

        assertEquals(3, result.size()); // 4, 5, 6 → 3 unique items
    }
}
