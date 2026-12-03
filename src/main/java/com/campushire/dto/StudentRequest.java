package com.campushire.dto;

import com.campushire.validation.ValidBranch;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StudentRequest(
        @NotBlank @Size (min = 2, max = 60) String name,
        @NotBlank @Email @Size(max=120) String email,
        @NotBlank @ValidBranch String branch,
        @NotNull @DecimalMin ("0.0") @DecimalMax ("10.0") @Digits (integer = 2, fraction = 2) Double cgpa){
  
}
