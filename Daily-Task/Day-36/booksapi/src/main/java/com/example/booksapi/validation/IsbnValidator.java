package com.example.booksapi.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }

        String normalized = value.replace("-", "").replace(" ", "");

        if (normalized.matches("\\d{9}[\\dXx]")) {
            return hasValidIsbn10Checksum(normalized.toUpperCase());
        }

        if (normalized.matches("\\d{13}")) {
            return hasValidIsbn13Checksum(normalized);
        }

        return false;
    }

    private boolean hasValidIsbn10Checksum(String isbn) {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            int digit = i == 9 && isbn.charAt(i) == 'X'
                    ? 10
                    : isbn.charAt(i) - '0';
            sum += (10 - i) * digit;
        }
        return sum % 11 == 0;
    }

    private boolean hasValidIsbn13Checksum(String isbn) {
        int sum = 0;
        for (int i = 0; i < 13; i++) {
            int digit = isbn.charAt(i) - '0';
            sum += (i % 2 == 0 ? 1 : 3) * digit;
        }
        return sum % 10 == 0;
    }
}
