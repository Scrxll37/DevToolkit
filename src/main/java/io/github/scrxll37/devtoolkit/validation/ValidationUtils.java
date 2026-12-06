package io.github.scrxll37.devtoolkit.validation;

import java.util.regex.Pattern;

/**
 * Lightweight format and strength checks for user-provided strings.
 */
public final class ValidationUtils {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^(?=.{1,254}$)(?=.{1,64}@)[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+"
                    + "(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*@"
                    + "[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?"
                    + "(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)*"
                    + "\\.[A-Za-z]{2,}$");

    private ValidationUtils() {
    }

    /**
     * Checks a practical email address format without performing mailbox verification.
     *
     * @param email email address to check
     * @return {@code true} when the address has a non-empty local part and a
     *         dotted domain with valid label boundaries; {@code false} for {@code null}
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Checks that a password has at least eight Unicode code points and includes
     * an uppercase letter, a lowercase letter, a digit, and a non-whitespace symbol.
     *
     * @param password password to check
     * @return {@code true} when all strength requirements are met; {@code false}
     *         for {@code null}
     */
    public static boolean isStrongPassword(String password) {
        if (password == null || password.codePointCount(0, password.length()) < 8) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (int offset = 0; offset < password.length();) {
            int codePoint = password.codePointAt(offset);
            hasUppercase |= Character.isUpperCase(codePoint);
            hasLowercase |= Character.isLowerCase(codePoint);
            hasDigit |= Character.isDigit(codePoint);
            hasSpecial |= !Character.isLetterOrDigit(codePoint) && !Character.isWhitespace(codePoint);
            offset += Character.charCount(codePoint);
        }
        return hasUppercase && hasLowercase && hasDigit && hasSpecial;
    }
}
