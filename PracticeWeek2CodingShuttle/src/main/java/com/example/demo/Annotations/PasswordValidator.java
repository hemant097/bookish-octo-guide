package com.example.demo.Annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<PasswordValidation,String> {
    @Override
    public boolean isValid(String password, ConstraintValidatorContext constraintValidatorContext) {
    	
    	if(validPassword(password))
    		return true;
    	
        
        return false;
    }
    
    public boolean validPassword(String password) {
    	
    	if(password.length()<10)
    		return false;
    	
    	boolean hasUpperCase = false;
    	boolean hasLowerCase = false;
    	boolean hasSpecialChar = false;
    	
    	String specialCharacters = "!@#$%^&*()_+-={}[]|;':<>,.?";
    	
    	for(int i=0;i<password.length();i++) {
    		
    		char c = password.charAt(i);
    		
    		if(Character.isUpperCase(c))
    			hasUpperCase=true;
    		else if(Character.isLowerCase(c))
    			hasLowerCase=true;
    		else if(specialCharacters.indexOf(c)!=-1)
    			hasSpecialChar=true;
    		
    		//early exit
    		if(hasLowerCase && hasUpperCase && hasSpecialChar)
    			return true;
    	}
    	
    	return false;
    }
}