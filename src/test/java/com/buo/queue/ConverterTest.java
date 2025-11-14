package com.buo.queue;

import com.buo.queue.Converter.PhoneNumberConverter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneNumberConverterTest {

    @Test
    void testConvertNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            PhoneNumberConverter.convert(null);
        });
    }

    @Test
    void testConvertDigitsOnly() {
        String result = PhoneNumberConverter.convert("1234567");
        // convierte solo dígitos → rellena a 11 → formatea
        assertEquals("123-4567-0000", result);
    }

    @Test
    void testConvertTruncatesWhenLong() {
        String result = PhoneNumberConverter.convert("123456789012345");
        // se recortan los primeros 11 dígitos → 12345678901
        assertEquals("123-4567-8901", result);
    }

    @Test
    void testValidCharacters() {
        assertTrue(PhoneNumberConverter.isValidPhoneCharacter('A'));
        assertTrue(PhoneNumberConverter.isValidPhoneCharacter('z'));
        assertTrue(PhoneNumberConverter.isValidPhoneCharacter('5'));
        assertTrue(PhoneNumberConverter.isValidPhoneCharacter('-'));

        assertFalse(PhoneNumberConverter.isValidPhoneCharacter('@'));
        assertFalse(PhoneNumberConverter.isValidPhoneCharacter('#'));
    }
}
