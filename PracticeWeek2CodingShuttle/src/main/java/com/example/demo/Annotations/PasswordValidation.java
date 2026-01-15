package com.example.demo.Annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {PasswordValidator.class})

public @interface PasswordValidation {


    String message() default "Enter the password atleast 10 chars 1 lowercase 1 uppercase 1 special";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
