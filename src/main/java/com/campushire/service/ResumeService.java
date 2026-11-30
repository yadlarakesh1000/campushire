package com.campushire.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.unit.DataSize;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.campushire.config.CampusHireProperties;
import com.campushire.dto.ResumeFile;
import com.campushire.dto.ResumeResponse;
import com.campushire.dto.StudentResponse;
import com.campushire.storage.ResumeStorage;

@Service
public class ResumeService {

    private static final byte[] PDF_MAGIC = "%PDF-".getBytes(StandardCharsets.US_ASCII);   

    private final ResumeStorage storage;                                                   
    private final StudentService studentService;
    private final DataSize maxSize;

    public ResumeService(ResumeStorage storage, StudentService studentService, CampusHireProperties properties) {
        this.storage = storage;
        this.studentService = studentService;
        this.maxSize = properties.storage().maxResumeSize();
    }

    public ResumeResponse upload(Long studentId, MultipartFile file) {
        studentService.getStudentById(studentId);                                         
        validate(file);
        try (InputStream in = file.getInputStream()) {
            storage.save(studentId, in);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not store resume of student " + studentId, e);   
        }
        return new ResumeResponse(studentId, file.getOriginalFilename(), file.getSize());
    }

    public ResumeFile download(Long studentId) {
        StudentResponse student = studentService.getStudentById(studentId);
        return new ResumeFile(student.name() + " - Resume.pdf", storage.load(studentId));  
    }
     private void validate(MultipartFile file) {
        if (file.isEmpty()) {                                                               
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resume file is empty");
        }
        if (file.getSize() > maxSize.toBytes()) {                                           
            throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE, "Resume must be at most " + maxSize.toMegabytes() + " MB");
        }
        String name = file.getOriginalFilename();
        if (name == null || !name.toLowerCase(Locale.ROOT).endsWith(".pdf")) {              
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Only .pdf files are allowed");
        }
        if (!MediaType.APPLICATION_PDF_VALUE.equals(file.getContentType())) {               
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Content-Type must be application/pdf");
        }
        if (!startsWithPdfMagic(file)) {                                                    
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "File content is not a PDF");
        }
    }

    private boolean startsWithPdfMagic(MultipartFile file) {
        try (InputStream in = file.getInputStream()) {
            return Arrays.equals(in.readNBytes(PDF_MAGIC.length), PDF_MAGIC);              
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}