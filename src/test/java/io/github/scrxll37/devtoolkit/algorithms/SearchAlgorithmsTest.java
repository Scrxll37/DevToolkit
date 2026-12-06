package io.github.scrxll37.devtoolkit.algorithms;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SearchAlgorithmsTest {
    @Test
    void binarySearchFindsValuesAndFirstDuplicate() {
        assertEquals(2, SearchAlgorithms.binarySearch(new int[] {1, 3, 5, 7}, 5));
        assertEquals(1, SearchAlgorithms.binarySearch(new int[] {1, 3, 3, 3, 8}, 3));
    }

    @Test
    void binarySearchHandlesMissingAndEmptyArrays() {
        assertEquals(-1, SearchAlgorithms.binarySearch(new int[] {1, 3, 5}, 4));
        assertEquals(-1, SearchAlgorithms.binarySearch(new int[0], 4));
    }

    @Test
    void binarySearchRejectsNull() {
        assertThrows(NullPointerException.class, () -> SearchAlgorithms.binarySearch(null, 1));
    }

    @Test
    void linearSearchReturnsFirstMatchOrMinusOne() {
        assertEquals(1, SearchAlgorithms.linearSearch(new int[] {4, 7, 7, 9}, 7));
        assertEquals(-1, SearchAlgorithms.linearSearch(new int[] {4, 7, 9}, 2));
        assertEquals(-1, SearchAlgorithms.linearSearch(new int[0], 2));
    }

    @Test
    void linearSearchRejectsNull() {
        assertThrows(NullPointerException.class, () -> SearchAlgorithms.linearSearch(null, 1));
    }

    @Test
    void mergeSortReturnsSortedCopyWithoutChangingInput() {
        int[] input = {5, -1, 5, 0, Integer.MAX_VALUE, Integer.MIN_VALUE};
        int[] sorted = SearchAlgorithms.mergeSort(input);

        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, 5, 5, Integer.MAX_VALUE}, sorted);
        assertArrayEquals(new int[] {5, -1, 5, 0, Integer.MAX_VALUE, Integer.MIN_VALUE}, input);
        assertNotSame(input, sorted);
    }

    @Test
    void mergeSortHandlesEmptyAndSingleElementArrays() {
        assertArrayEquals(new int[0], SearchAlgorithms.mergeSort(new int[0]));
        assertArrayEquals(new int[] {4}, SearchAlgorithms.mergeSort(new int[] {4}));
    }

    @Test
    void mergeSortRejectsNull() {
        assertThrows(NullPointerException.class, () -> SearchAlgorithms.mergeSort(null));
    }
}
