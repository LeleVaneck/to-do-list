package com.Lele.to_do_list.validation;

import com.Lele.to_do_list.validation.impl.MandatoryFieldValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * The {@code MandatoryField} annotation is used for validation of a property to ensure it is not null or an empty string.
 * It is applied to fields and parameters and is validated by the {@link MandatoryFieldValidator} class.
 * <p>
 * If the property value is null or an empty string, an error message defined in {@link ValidationMessages#VALUE_SHOULD_NOT_BE_NULL} is returned.
 * This annotation is retained at runtime.
 *
 * @see MandatoryFieldValidator
 */
@Constraint(validatedBy = MandatoryFieldValidator.class)
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MandatoryField {
    String message() default ValidationMessages.VALUE_SHOULD_NOT_BE_NULL;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
