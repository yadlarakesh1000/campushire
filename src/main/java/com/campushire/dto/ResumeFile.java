package com.campushire.dto;

import org.springframework.core.io.Resource;

public record ResumeFile(String downloadName, Resource content) {
}