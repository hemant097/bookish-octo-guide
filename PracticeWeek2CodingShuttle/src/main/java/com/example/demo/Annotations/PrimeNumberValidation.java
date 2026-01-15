package com.example.demo.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {PrimeNumberValidator.class})

public @interface PrimeNumberValidation {


    String message() default "Enter the number in prime";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
