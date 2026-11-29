package com.campushire.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

public class BranchValidator implements ConstraintValidator<ValidBranch, String> {          

    private static final Set<String> BRANCHES = Set.of("CSE", "ECE", "EEE", "MECH", "CIVIL", "IT");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;                                                                  
        }
        return BRANCHES.contains(value);
    }
}