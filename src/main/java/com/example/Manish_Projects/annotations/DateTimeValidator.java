package com.example.Manish_Projects.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeValidator implements ConstraintValidator<DateTimeAnnotation, LocalDateTime> {

    private String pattern;
    private String zone;

    public DateTimeValidator(DateTimeAnnotation annotation) {
        this.pattern = annotation.pattern();
        this.zone = annotation.zone();
    }

    @Override
    public void initialize(DateTimeAnnotation constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(LocalDateTime localDateTime, ConstraintValidatorContext constraintValidatorContext) {
        if (localDateTime == null) return true; //Handle @NotNull case
        try {
            ZonedDateTime zonedDateTime = LocalDateTime.now().atZone(ZoneId.of(zone));
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
            String formatted = zonedDateTime.format(formatter);

            return formatted!=null && !formatted.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}
