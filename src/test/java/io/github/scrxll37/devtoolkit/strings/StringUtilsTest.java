package io.github.scrxll37.devtoolkit.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.Test;

class StringUtilsTest {
    @Test
    void reverseHandlesEmptyAndUnicodeStrings() {
        assertEquals("", StringUtils.reverse(""));
        assertEquals("cba", StringUtils.reverse("abc"));
        assertEquals("B\uD83D\uDE00A", StringUtils.reverse("A\uD83D\uDE00B"));
    }

    @Test
    void reverseRejectsNull() {
        assertThrows(NullPointerException.class, () -> StringUtils.reverse(null));
    }

    @Test
    void palindromeIgnoresCaseAndPunctuation() {
        assertTrue(StringUtils.isPalindrome("A man, a plan, a canal: Panama!"));
        assertTrue(StringUtils.isPalindrome(""));
        assertTrue(StringUtils.isPalindrome("!!!"));
        assertFalse(StringUtils.isPalindrome("hello"));
    }

    @Test
    void palindromeRejectsNull() {
        assertThrows(NullPointerException.class, () -> StringUtils.isPalindrome(null));
    }

    @Test
    void anagramIgnoresCaseAndPunctuation() {
        assertTrue(StringUtils.areAnagrams("Dormitory", "Dirty room!!"));
        assertTrue(StringUtils.areAnagrams("", "!!!"));
        assertFalse(StringUtils.areAnagrams("listen", "listens"));
    }

    @Test
    void anagramsRejectNull() {
        assertThrows(NullPointerException.class, () -> StringUtils.areAnagrams("a", null));
        assertThrows(NullPointerException.class, () -> StringUtils.areAnagrams(null, "a"));
    }

    @Test
    void wordFrequencyCountsLowercaseUnicodeWordsInEncounterOrder() {
        Map<String, Integer> frequencies = StringUtils.wordFrequency("Hello, hello! Café café 42.");

        assertEquals(Map.of("hello", 2, "café", 2, "42", 1), frequencies);
        assertEquals("hello", frequencies.keySet().iterator().next());
        assertThrows(UnsupportedOperationException.class, () -> frequencies.put("new", 1));
    }

    @Test
    void wordFrequencyHandlesEmptyTextAndRejectsNull() {
        assertTrue(StringUtils.wordFrequency("...").isEmpty());
        assertThrows(NullPointerException.class, () -> StringUtils.wordFrequency(null));
    }
}
