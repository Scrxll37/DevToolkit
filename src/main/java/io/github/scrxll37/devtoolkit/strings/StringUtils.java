package io.github.scrxll37.devtoolkit.strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Common string operations with Unicode-aware character handling.
 */
public final class StringUtils {
    private static final Pattern WORD_PATTERN = Pattern.compile("[\\p{L}\\p{N}]+");

    private StringUtils() {
    }

    /**
     * Reverses a string while keeping Unicode surrogate pairs intact.
     *
     * @param value string to reverse
     * @return the reversed string
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static String reverse(String value) {
        Objects.requireNonNull(value, "value must not be null");
        return new StringBuilder(value).reverse().toString();
    }

    /**
     * Checks whether a string reads the same forward and backward.
     *
     * <p>Comparison ignores case and all characters that are not letters or digits.</p>
     *
     * @param value string to check
     * @return {@code true} when the normalized characters form a palindrome
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static boolean isPalindrome(String value) {
        Objects.requireNonNull(value, "value must not be null");
        int[] normalized = value.codePoints()
                .filter(Character::isLetterOrDigit)
                .map(Character::toLowerCase)
                .toArray();
        for (int left = 0, right = normalized.length - 1; left < right; left++, right--) {
            if (normalized[left] != normalized[right]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks whether two strings contain the same letters and digits, ignoring
     * case and all non-alphanumeric characters.
     *
     * @param first first string
     * @param second second string
     * @return {@code true} when the normalized characters match
     * @throws NullPointerException if either argument is {@code null}
     */
    public static boolean areAnagrams(String first, String second) {
        Objects.requireNonNull(first, "first must not be null");
        Objects.requireNonNull(second, "second must not be null");
        int[] firstCharacters = normalizedCharacters(first);
        int[] secondCharacters = normalizedCharacters(second);
        return Arrays.equals(firstCharacters, secondCharacters);
    }

    /**
     * Counts words in encounter order, matching Unicode letters and digits.
     * Words are lowercased with {@link Locale#ROOT}; punctuation separates words.
     *
     * @param text text to count
     * @return an unmodifiable map from lowercase word to its frequency
     * @throws NullPointerException if {@code text} is {@code null}
     */
    public static Map<String, Integer> wordFrequency(String text) {
        Objects.requireNonNull(text, "text must not be null");
        Map<String, Integer> frequencies = new LinkedHashMap<>();
        Matcher matcher = WORD_PATTERN.matcher(text);
        while (matcher.find()) {
            String word = matcher.group().toLowerCase(Locale.ROOT);
            frequencies.merge(word, 1, Integer::sum);
        }
        return Collections.unmodifiableMap(frequencies);
    }

    private static int[] normalizedCharacters(String value) {
        int[] characters = value.codePoints()
                .filter(Character::isLetterOrDigit)
                .map(Character::toLowerCase)
                .toArray();
        Arrays.sort(characters);
        return characters;
    }
}
