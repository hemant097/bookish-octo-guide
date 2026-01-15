package com.example.demo.Annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumberValidation,Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext constraintValidatorContext) {

        for(int i=2;i*i<=value;i++){
            if(value%i==0)
                return false;
        }
        return true;
    }
}
