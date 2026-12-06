package io.github.scrxll37.devtoolkit.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationUtilsTest {
    @Test
    void emailValidationAcceptsCommonValidAddresses() {
        assertTrue(ValidationUtils.isValidEmail("person@example.com"));
        assertTrue(ValidationUtils.isValidEmail("first.last+tag@sub.example.co"));
    }

    @Test
    void emailValidationRejectsInvalidAddresses() {
        assertFalse(ValidationUtils.isValidEmail(null));
        assertFalse(ValidationUtils.isValidEmail(""));
        assertFalse(ValidationUtils.isValidEmail("person@localhost"));
        assertFalse(ValidationUtils.isValidEmail("person@example.c"));
        assertFalse(ValidationUtils.isValidEmail("person..name@example.com"));
        assertFalse(ValidationUtils.isValidEmail("person@-example.com"));
        assertFalse(ValidationUtils.isValidEmail(" person@example.com"));
    }

    @Test
    void passwordValidationRequiresLengthAndEveryCharacterClass() {
        assertTrue(ValidationUtils.isStrongPassword("Strong123!"));
        assertFalse(ValidationUtils.isStrongPassword(null));
        assertFalse(ValidationUtils.isStrongPassword("Aa1!abc"));
        assertFalse(ValidationUtils.isStrongPassword("lowercase1!"));
        assertFalse(ValidationUtils.isStrongPassword("UPPERCASE1!"));
        assertFalse(ValidationUtils.isStrongPassword("NoDigits!!"));
        assertFalse(ValidationUtils.isStrongPassword("NoSpecial1"));
        assertFalse(ValidationUtils.isStrongPassword("White space1"));
    }
}
