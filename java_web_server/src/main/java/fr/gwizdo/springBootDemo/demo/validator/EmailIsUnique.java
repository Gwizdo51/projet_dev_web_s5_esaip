package fr.gwizdo.springBootDemo.demo.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UniqueEmailValidator.class)
@Documented
public @interface EmailIsUnique {
    String message() default "This email is already used by another account";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
