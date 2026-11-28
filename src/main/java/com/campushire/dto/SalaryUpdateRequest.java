package com.campushire.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SalaryUpdateRequest( @JsonProperty (required = true) double salaryLpa) {
  
}
