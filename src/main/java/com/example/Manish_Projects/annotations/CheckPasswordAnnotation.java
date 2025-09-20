package com.example.Manish_Projects.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CheckPasswordValidator.class)
public @interface CheckPasswordAnnotation {

    String message() default "Invalid DateTime format";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
