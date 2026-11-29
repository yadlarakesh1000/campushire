package com.campushire.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.RECORD_COMPONENT, ElementType.TYPE_USE})  
@Retention(RetentionPolicy.RUNTIME)                                                                         
@Constraint(validatedBy = BranchValidator.class)                                                            
public @interface ValidBranch {

    String message() default "must be one of CSE, ECE, EEE, MECH, CIVIL, IT";     
    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}