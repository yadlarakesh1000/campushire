package com.campushire.controller;

import java.nio.charset.StandardCharsets;

import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.campushire.dto.ResumeFile;
import com.campushire.dto.ResumeResponse;
import com.campushire.service.ResumeService;

@RestController
@RequestMapping("/api/students/{id}/resume")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)                                  
    public ResumeResponse upload(@PathVariable Long id, @RequestParam("file") MultipartFile file) { 
        return resumeService.upload(id, file);
    }

    @GetMapping
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        ResumeFile resume = resumeService.download(id);
        ContentDisposition disposition = ContentDisposition.attachment()                          
                .filename(resume.downloadName(), StandardCharsets.UTF_8)
                .build();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)                                           
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .body(resume.content());                                                          
    }
}