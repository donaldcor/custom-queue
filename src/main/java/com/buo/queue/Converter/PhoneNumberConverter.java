package com.buo.queue.Converter;

import java.util.HashMap;
import java.util.Map;

public class PhoneNumberConverter {
    private static final Map<Character, String> MULTITAP = new HashMap<>();

    static {
        MULTITAP.put('A', "2");
        MULTITAP.put('B', "22");
        MULTITAP.put('C', "222");

        MULTITAP.put('D', "3");
        MULTITAP.put('E', "33");
        MULTITAP.put('F', "333");

        MULTITAP.put('G', "4");
        MULTITAP.put('H', "44");
        MULTITAP.put('I', "444");

        MULTITAP.put('J', "5");
        MULTITAP.put('K', "55");
        MULTITAP.put('L', "555");

        MULTITAP.put('M', "6");
        MULTITAP.put('N', "66");
        MULTITAP.put('O', "666");

        MULTITAP.put('P', "7");
        MULTITAP.put('Q', "77");
        MULTITAP.put('R', "777");
        MULTITAP.put('S', "7777");

        MULTITAP.put('T', "8");
        MULTITAP.put('U', "88");
        MULTITAP.put('V', "888");

        MULTITAP.put('W', "9");
        MULTITAP.put('X', "99");
        MULTITAP.put('Y', "999");
        MULTITAP.put('Z', "9999");
    }

    public static String convert(String phoneWithText) {
        if (phoneWithText == null) {
            throw new IllegalArgumentException("El número telefónico no puede ser null");
        }

        StringBuilder rawDigits = new StringBuilder();

        // Convertir parte por parte
        for (char c : phoneWithText.toUpperCase().toCharArray()) {
            if (Character.isDigit(c)) {
                rawDigits.append(c);
            } else if (MULTITAP.containsKey(c)) {
                rawDigits.append(MULTITAP.get(c));
            }
        }

        // Ajustar a 11 dígitos
        String digits = rawDigits.toString();
        if (digits.length() < 11) {
            while (digits.length() < 11) digits += "0";
        } else if (digits.length() > 11) {
            digits = digits.substring(0, 11);
        }

        return formatPhoneNumber(digits);
    }

    private static String formatPhoneNumber(String digits) {
        if (digits.length() != 11) return digits;
        return digits.substring(0, 3) + "-" +
               digits.substring(3, 7) + "-" +
               digits.substring(7, 11);
    }

    public static boolean isValidPhoneCharacter(char c) {
        return Character.isDigit(c)
                || MULTITAP.containsKey(Character.toUpperCase(c))
                || c == '-' || c == ' ' || c == '(' || c == ')';
    }
}
