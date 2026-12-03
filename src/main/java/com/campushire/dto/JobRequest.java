package com.campushire.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record JobRequest( @NotBlank @Size(max = 100)String title,
@NotBlank @Size (max=60)String company,
@NotBlank @Size(max=80) String location,
@NotNull  @Positive @DecimalMax("100.0")double salaryLpa) {
  
}
