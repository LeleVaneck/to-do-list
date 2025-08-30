package com.Lele.to_do_list.validation.impl;

import com.Lele.to_do_list.validation.MandatoryField;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * The MandatoryFieldValidator is a custom {@link jakarta.validation.ConstraintValidator} that checks if a given value is not null.
 * If the provided value is of type {@link String}, it also checks if the string is not empty.
 *
 * <p>This validator is typically used with the {@link MandatoryField} annotation on a field or parameter to specify that the value
 * of that field or parameter must not be null and, in case of strings, must not be empty.
 *
 * @see MandatoryField
 */
public class MandatoryFieldValidator implements ConstraintValidator<MandatoryField, Object> {

    @Override
    public boolean isValid(Object requiredField,
                           ConstraintValidatorContext cxt) {
        if (requiredField != null) {
            if (requiredField instanceof String) {
                return !((String) requiredField).isEmpty();
            }
            return true;
        } else {
            return false;
        }
    }
}
