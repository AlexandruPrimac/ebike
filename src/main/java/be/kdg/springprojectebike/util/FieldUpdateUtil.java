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
    public static void updateFieldIfNotNull(String value, Consumer<String> setter) {
        if (StringUtils.hasText(value)) {
            setter.accept(value);
        }
    }

    /**
     * Updates the given field with the provided Double value if it's not null.
     *
     * @param value the value to check and set
     * @param setter the setter method (or action) to apply to the field if the value is valid
     */
    public static void updateFieldIfNotNull(Double value, Consumer<Double> setter) {
        if (value != null) {
            setter.accept(value);
        }
    }

    /**
     * Updates the given field with the provided Integer value if it's not null.
     *
     * @param value the value to check and set
     * @param setter the setter method (or action) to apply to the field if the value is valid
     */
    public static void updateFieldIfNotNull(Integer value, Consumer<Integer> setter) {
        if (value != null) {
            setter.accept(value);
        }
    }

    /**
     * Updates the given field with the provided Enum value if it's not null.
     *
     * @param value the value to check and set
     * @param setter the setter method (or action) to apply to the field if the value is valid
     */
    public static <E extends Enum<E>> void updateFieldIfNotNull(E value, Consumer<E> setter) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
