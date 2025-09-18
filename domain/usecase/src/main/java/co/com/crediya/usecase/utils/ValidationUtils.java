package co.com.crediya.usecase.utils;

import co.com.crediya.model.exceptions.BusinessLogicException;
import co.com.crediya.model.constants.BusinessLogicConstants;

import java.util.regex.Pattern;

public final class ValidationUtils {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,63}$");

    private ValidationUtils() {
    }

    public static void validateNotNull(Object value, String errorCode, String errorMessage) {
        if (value == null) {
            throw new BusinessLogicException(errorCode, errorMessage);
        }
    }

    public static void validateNotEmpty(String value, String errorCode, String errorMessage) {
        if (value == null || value.isBlank()) {
            throw new BusinessLogicException(errorCode, errorMessage);
        }
    }

    public static void validateEmail(String email, String errorCode, String errorMessage) {
        validateNotEmpty(email, errorCode, errorMessage);
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new BusinessLogicException(errorCode, errorMessage);
        }
    }
}