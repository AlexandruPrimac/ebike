package be.kdg.springprojectebike.util;

import org.springframework.util.StringUtils;

import java.util.function.Consumer;

public class FieldUpdateUtil {

    /**
     * Updates the given field with the provided value if the value is not empty or null.
     *
     * @param value the value to check and set
     * @param setter the setter method (or action) to apply to the field if the value is valid
     */
    public static void updateFieldIfNotEmpty(String value, Consumer<String> setter) {
        if (StringUtils.hasText(value)) {
            setter.accept(value);
        }
    }
}
